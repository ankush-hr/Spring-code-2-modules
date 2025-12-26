package com.codingankush.modules2intro.services;

import com.codingankush.modules2intro.dto.EmployeeDto;
import com.codingankush.modules2intro.entities.EmployeeEntity;
import com.codingankush.modules2intro.repositories.EmployeeRepositories;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.security.Key;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepositories employeeRepositories;
    private final ModelMapper modelMapper ;

    public EmployeeService(EmployeeRepositories employeeRepositories, ModelMapper modelMapper) {
        this.employeeRepositories = employeeRepositories;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDto> getEmployeeById(Long Id) {
        Optional<EmployeeEntity> employeeEntity = employeeRepositories.findById(Id);
        return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity1 , EmployeeDto.class));
//        return modelMapper.map(employeeEntity , EmployeeDto.class);
    }

    public List<EmployeeDto> getname() {
        List<EmployeeEntity> employeeEntities = employeeRepositories.findAll();
        return  employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class))
                .collect(Collectors.toList());
    }

    public EmployeeDto createNewNewEmployee(EmployeeDto inputEmployee) {
        EmployeeEntity toSaveEntity = modelMapper.map(inputEmployee,EmployeeEntity.class);
        EmployeeEntity savedEmployeeEntity =  employeeRepositories.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity , EmployeeDto.class);
    }

    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDto , EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity =employeeRepositories.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity , EmployeeDto.class);

    }
    public boolean isExistsId(Long employeeId){
        return employeeRepositories.existsById(employeeId);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        boolean exists =isExistsId(employeeId);
        if(!exists) return false ;
        employeeRepositories.deleteById(employeeId);
        return true;
    }

    public EmployeeDto updatePartialEmployeeById(Long employeeId, Map<String, String> updates) {
        boolean exists =isExistsId(employeeId);
        if(!exists) return null ;
        EmployeeEntity employeeEntity =  employeeRepositories.findById(employeeId).get();
        updates.forEach((filed , value) ->{
            Field fieldToBeUpdate = ReflectionUtils.findField(EmployeeEntity.class , filed);
            fieldToBeUpdate.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdate , employeeEntity , value);
        });
        return modelMapper.map(employeeRepositories.save(employeeEntity) , EmployeeDto.class);
    }
}
