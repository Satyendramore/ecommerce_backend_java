package com.sadawork.ecomerce.proj.service;

import com.sadawork.ecomerce.proj.model.productdetails;
import com.sadawork.ecomerce.proj.repo.productrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class productservice {
    @Autowired
    productrepo rape;
    public List<productdetails> showdata() {
        return rape.findAll();
    }

    public productdetails showspecificdata(int id) {
        for(productdetails p:showdata()){
            if(p.getId()==id){
                return p;
            }
        }
        return null;
    }

    public void adddetails(productdetails productdetails) {
        rape.save(productdetails);
    }

    public productdetails updatedetails(int id, productdetails productdetails) {
        for(productdetails p:showdata()){
            if(p.getId()==id){
                p.setDescription(productdetails.getDescription());
                p.setPrice(productdetails.getPrice());
                p.setName(productdetails.getName());
                rape.save(p);
               return p;
            }
        }
        return null;
    }

    public void deletedetails(int id) {
        rape.deleteById(id);
    }

    public List<productdetails> getdatakey(String keyword) {
           return rape.findBydescriptionContaining(keyword);
    }


    public productdetails addimage(productdetails productdetails, MultipartFile image) throws IOException {
        productdetails.setImagename(image.getOriginalFilename());
        productdetails.setImagetype(image.getContentType());
        productdetails.setImage(image.getBytes());
       return rape.save(productdetails);

    }
}
