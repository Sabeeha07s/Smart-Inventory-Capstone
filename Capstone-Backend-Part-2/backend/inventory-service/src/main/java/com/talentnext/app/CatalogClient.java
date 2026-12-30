package com.talentnext.app;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*; import java.util.*;
@FeignClient(name="product-service") public interface CatalogClient { @GetMapping("/api/products/{id}") Map<String,Object> product(@PathVariable("id") long id,@RequestHeader("Authorization") String token); }