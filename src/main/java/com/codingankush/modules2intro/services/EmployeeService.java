package com.codingankush.modules2intro.services;

import com.codingankush.modules2intro.dto.EmployeeDto;
import com.codingankush.modules2intro.entities.EmployeeEntity;
import com.codingankush.modules2intro.exception.ResourceNotFoundException;
import com.codingankush.modules2intro.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper ;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDto> getEmployeeById(Long Id) {
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(Id);
        return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity1 , EmployeeDto.class));
//        return modelMapper.map(employeeEntity , EmployeeDto.class);
    }

    public List<EmployeeDto> getname() {
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        return  employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class))
                .collect(Collectors.toList());
    }

    public EmployeeDto createNewNewEmployee(EmployeeDto inputEmployee) {
        EmployeeEntity toSaveEntity = modelMapper.map(inputEmployee,EmployeeEntity.class);
        EmployeeEntity savedEmployeeEntity =  employeeRepository.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity , EmployeeDto.class);
    }

    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto employeeDto) {
        isExistsId(employeeId);
        EmployeeEntity employeeEntity = modelMapper.map(employeeDto , EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity , EmployeeDto.class);

    }
    public void isExistsId(Long employeeId){
        boolean exists =employeeRepository.existsById(employeeId);
        if(!exists) throw new ResourceNotFoundException("Employee not found with this id: "+employeeId);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        isExistsId(employeeId);
        employeeRepository.deleteById(employeeId);
        return true;
    }

    public EmployeeDto updatePartialEmployeeById(Long employeeId, Map<String, String> updates) {
        isExistsId(employeeId);
        EmployeeEntity employeeEntity =  employeeRepository.findById(employeeId).get();
        updates.forEach((filed , value) ->{
            Field fieldToBeUpdate = ReflectionUtils.findField(EmployeeEntity.class , filed);
            fieldToBeUpdate.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdate , employeeEntity , value);
        });
        return modelMapper.map(employeeRepository.save(employeeEntity) , EmployeeDto.class);
    }
}
