package edu.icet.service;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.CustomerEntity;
import edu.icet.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    final CustomerRepository repository;
    final ObjectMapper objectMapper;
    @Override
    public List<CustomerDto> getAll() {
        List<CustomerEntity> customerEntities = repository.findAll();
        List<CustomerDto> customerDtoList = new ArrayList<>();

        customerEntities.forEach(customerEntity -> {
            customerDtoList.add(objectMapper.convertValue(customerEntity, CustomerDto.class));
        });

        return customerDtoList;
    }

    @Override
    public boolean addCustomer(CustomerDto customerDto) {
        repository.save(objectMapper.convertValue(customerDto, CustomerEntity.class));
        return true;
    }

    @Override
    public boolean updateCustomer(CustomerDto customerDto) {
        repository.save(objectMapper.convertValue(customerDto, CustomerEntity.class));
        return true;
    }

    @Override
    public boolean deleteCustomer(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public CustomerDto searchById(Integer id) {
        return objectMapper.convertValue(repository.findById(id), CustomerDto.class);
    }

    @Override
    public List<CustomerDto> searchByName(String name) {
        List<CustomerEntity> customerEntities = repository.searchByName(name);
        List<CustomerDto> customerDtoList = new ArrayList<>();

        customerEntities.forEach(customerEntity -> {
            customerDtoList.add(objectMapper.convertValue(customerEntity, CustomerDto.class));
        });

        return customerDtoList;
    }




}
