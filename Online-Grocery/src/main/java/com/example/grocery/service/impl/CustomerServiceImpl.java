package com.example.grocery.service.impl;

import com.example.grocery.dto.CustomerDto;
import com.example.grocery.entity.Customer;
import com.example.grocery.exception.NotFoundException;
import com.example.grocery.repository.CustomerRepository;
import com.example.grocery.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repo;

    private static CustomerDto toDto(Customer c) {
        return new CustomerDto(c.getId(), c.getName(), c.getEmail(), c.getAddress(), c.getPhone());
    }

    private static void copy(CustomerDto dto, Customer c) {
        c.setName(dto.name());
        c.setEmail(dto.email());
        c.setAddress(dto.address());
        c.setPhone(dto.phone());
    }

    @Override
    public CustomerDto create(CustomerDto dto) {
        Customer c = new Customer();
        copy(dto, c);
        return toDto(repo.save(c));
    }

    @Override
    public CustomerDto get(Long id) {
        Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
        return toDto(c);
    }

    @Override
    public Page<CustomerDto> list(Pageable pageable) {
        return repo.findAll(pageable).map(CustomerServiceImpl::toDto);
    }

    @Override
    public CustomerDto update(Long id, CustomerDto dto) {
        Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
        copy(dto, c);
        return toDto(repo.save(c));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Customer not found");
        repo.deleteById(id);
    }
}