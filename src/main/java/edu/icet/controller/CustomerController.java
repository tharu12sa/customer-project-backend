package edu.icet.controller;

import edu.icet.dto.CustomerDto;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService service;

    @GetMapping("/getCustomer")
    public List<CustomerDto> getAll(){
        return service.getAll();
    }

    @PostMapping("/add")
    public boolean addCustomer(@RequestBody CustomerDto customerDto){
        return service.addCustomer(customerDto);
    }

    @PutMapping("/update")
    public boolean updateCustomer(@RequestBody CustomerDto customerDto){
        return service.updateCustomer(customerDto);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deletebyId(@PathVariable Integer id){
        return service.deleteCustomer(id);
    }

    @GetMapping("/search-by-id/{id}")
    public CustomerDto searchById(@PathVariable Integer id){
        return service.searchById(id);
    }

    @GetMapping("/search-by-name/{name}")
    public List<CustomerDto> searchByName(@PathVariable String name){
        return service.searchByName(name);
    }
}
