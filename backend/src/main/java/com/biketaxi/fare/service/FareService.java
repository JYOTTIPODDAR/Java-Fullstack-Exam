package com.biketaxi.fare.service;
import com.biketaxi.fare.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
@Service
public class FareService {
 @Value("${biketaxi.fare.base:25}") private BigDecimal base;
 @Value("${biketaxi.fare.per-km:10}") private BigDecimal perKm;
 @Value("${biketaxi.fare.surge:1.0}") private BigDecimal surge;
 public FareEstimateResponse estimate(FareEstimateRequest req){
  BigDecimal distance=BigDecimal.valueOf(req.distanceKm());
  BigDecimal raw=base.add(perKm.multiply(distance));
  BigDecimal total=raw.multiply(surge).setScale(2,RoundingMode.HALF_UP);
  return new FareEstimateResponse(req.distanceKm(),base,surge,total);
 }
}
