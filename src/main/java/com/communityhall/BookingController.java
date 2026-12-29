package com.communityhall;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.*;
@RestController @RequestMapping("/api") @CrossOrigin
public class BookingController{
 private final BookingRepository repo;
 public BookingController(BookingRepository repo){this.repo=repo;}
 @GetMapping("/halls") public List<Map<String,Object>> halls(){return List.of(
  hall("The Grand Pavilion",800,65000,"A grand celebration space with a dramatic stage and chandelier lighting"),
  hall("The Crystal Garden",450,42000,"A bright contemporary hall with garden-inspired styling"),
  hall("The Royal Orchid",250,28000,"An intimate premium space for family celebrations"));}
 private Map<String,Object> hall(String n,int c,int p,String d){return Map.of("name",n,"capacity",c,"price",p,"description",d);}
 @PostMapping("/bookings") public ResponseEntity<?> create(@RequestBody Booking b){
  if(b.getCustomerName()==null||b.getCustomerName().isBlank()||b.getHallName()==null||b.getEventDate()==null||b.getGuests()<1)
   return ResponseEntity.badRequest().body(Map.of("error","Please complete all required fields."));
  if(b.getEventDate().isBefore(LocalDate.now()))return ResponseEntity.badRequest().body(Map.of("error","Please choose a future date."));
  if(repo.existsByHallNameAndEventDateAndStatusNot(b.getHallName(),b.getEventDate(),"CANCELLED"))
   return ResponseEntity.status(409).body(Map.of("error","This hall is already booked on that date."));
  b.setStatus("CONFIRMED");return ResponseEntity.ok(repo.save(b));
 }
 @GetMapping("/bookings") public List<Booking> all(){return repo.findAllByOrderByCreatedAtDesc();}
 @GetMapping("/bookings/{code}") public Booking one(@PathVariable String code){return repo.findAll().stream().filter(b->code.equalsIgnoreCase(b.getBookingCode())).findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @GetMapping(value="/bookings/{code}/qr",produces=MediaType.IMAGE_PNG_VALUE)
 public ResponseEntity<byte[]> qr(@PathVariable String code,@RequestParam(required=false) String base) throws Exception{
  Booking b=one(code);String root=(base==null||base.isBlank()?"http://localhost:8080":base).replaceAll("/+$","");
  String target=root+"/booking.html?code="+b.getBookingCode();
  BitMatrix matrix=new QRCodeWriter().encode(target,BarcodeFormat.QR_CODE,420,420);
  ByteArrayOutputStream out=new ByteArrayOutputStream();MatrixToImageWriter.writeToStream(matrix,"PNG",out);
  return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(out.toByteArray());
 }
 @GetMapping("/stats") public Map<String,Object> stats(){List<Booking> all=repo.findAll();return Map.of("total",all.size(),"confirmed",all.stream().filter(b->"CONFIRMED".equals(b.getStatus())).count(),"revenue",all.stream().filter(b->"CONFIRMED".equals(b.getStatus())).mapToDouble(Booking::getAmount).sum());}
 @PatchMapping("/bookings/{id}/cancel") public ResponseEntity<?> cancel(@PathVariable Long id){Booking b=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));b.setStatus("CANCELLED");repo.save(b);return ResponseEntity.ok(Map.of("status","CANCELLED"));}
}