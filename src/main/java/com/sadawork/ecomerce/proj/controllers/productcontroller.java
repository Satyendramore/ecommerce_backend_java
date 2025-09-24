package com.sadawork.ecomerce.proj.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sadawork.ecomerce.proj.model.productdetails;
import com.sadawork.ecomerce.proj.service.productservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@CrossOrigin
public class productcontroller {
    @Autowired
    private productservice service;

    @GetMapping("/data")
    public List<productdetails> showdata() {
        return service.showdata();
    }

    @GetMapping("/data/{id}")
    public productdetails ShowSpecificDetails(@PathVariable int id) {
        return service.showspecificdata(id);
    }

    @PostMapping("/data")
    public ResponseEntity<productdetails> addProductDetails(@RequestBody productdetails productdetails) {
        service.adddetails(productdetails);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/data/{id}")
    public ResponseEntity<productdetails> updateProductDetails(@PathVariable int id, @RequestBody productdetails productdetails) {
        productdetails p = service.updatedetails(id, productdetails);
        return new ResponseEntity<>(p, HttpStatus.CREATED);
    }

    @DeleteMapping("/data/{id}")
    public ResponseEntity<productdetails> deleteProductDetails(@PathVariable int id) {
        service.deletedetails(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/data/keyword/{keyword}")
    public ResponseEntity<List<productdetails>> showkeyword(@PathVariable String keyword) {
        List<productdetails> l = service.getdatakey(keyword);
        return new ResponseEntity<>(l, HttpStatus.OK);
    }

    @PostMapping("/data/image")
    public ResponseEntity<?> showimage(
            @RequestPart productdetails productdetails,
            @RequestPart MultipartFile image) {

        try {
            service.addimage(productdetails, image);
            return new ResponseEntity<>(productdetails, HttpStatus.CREATED);
        } catch(Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


   @GetMapping("/data/image/{id}")
    public ResponseEntity<byte[]> showimage(@PathVariable int id) {
      productdetails p=  service.showspecificdata(id);
     byte[]rq= p.getImage();
     return new ResponseEntity<>(rq, HttpStatus.OK);

   }












}
