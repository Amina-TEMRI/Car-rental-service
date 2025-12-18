package com.coderdot.services.admin;

import com.coderdot.dtos.BookACarDto;
import com.coderdot.dtos.CarDto;
import com.coderdot.dtos.CarDtoList;
import com.coderdot.dtos.SearchCarDto;
import com.coderdot.entities.BookACar;
import com.coderdot.entities.CarEntity;
import com.coderdot.enums.BookCarStatus;
import com.coderdot.mappers.BookACarMapper;
import com.coderdot.mappers.CarMapper;
import com.coderdot.repositories.BookACarRepository;
import com.coderdot.repositories.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final CarRepository carRepository;

    private final BookACarRepository bookACarRepository;
    private final CarMapper carMapper;
    private final BookACarMapper bookACarMapper;


    @Override
    public boolean postCar(CarDto carDto) {
        try {
            CarEntity carEntity = new CarEntity();
            carEntity.setName(carDto.getName());
            carEntity.setBrand(carDto.getBrand());
            carEntity.setColor(carDto.getColor());
            carEntity.setPrice(carDto.getPrice());
            carEntity.setType(carDto.getType());
            carEntity.setDescription(carDto.getDescription());
            carEntity.setModelYear(carDto.getModelYear());
            carEntity.setTransmission(carDto.getTransmission());
            carEntity.setImage(carDto.getImage().getBytes());
            carRepository.save(carEntity);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<CarDto> getAllCars() {
        return carRepository.findAll().stream().map(car -> carMapper.toDto(car)).collect(Collectors.toList());
    }

    @Override
    public void deleteCar(Long carId) {
        carRepository.deleteById(carId);
    }

    @Override
    public CarDto getCarById(Long cardId) {
        Optional<CarEntity> optionalCar = carRepository.findById(cardId);
        return optionalCar.map(car -> carMapper.toDto(car)).orElse(null);
    }

    @Override
    public boolean updateCar(Long carId, CarDto carDto) throws IOException {
        Optional<CarEntity> optionalCar = carRepository.findById(carId);
        if (optionalCar.isPresent()) {
            CarEntity existingCarEntity = optionalCar.get();
            existingCarEntity.setName(carDto.getName());
            existingCarEntity.setBrand(carDto.getBrand());
            existingCarEntity.setColor(carDto.getColor());
            existingCarEntity.setPrice(carDto.getPrice());
            existingCarEntity.setType(carDto.getType());
            existingCarEntity.setDescription(carDto.getDescription());
            existingCarEntity.setModelYear(carDto.getModelYear());
            existingCarEntity.setTransmission(carDto.getTransmission());
            if (carDto.getImage() != null)
                existingCarEntity.setImage(carDto.getImage().getBytes());
            carRepository.save(existingCarEntity);
            return true;
        }
        return false;
    }

    @Override
    public List<BookACarDto> getBookings() {
        return bookACarRepository.findAll()
                .stream()
                .map(bookACarMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public boolean changeBookingStatus(Long bookingId, String status) {
        Optional<BookACar> optionalBookACar = bookACarRepository.findById(bookingId);
        if (optionalBookACar.isPresent()) {
            BookACar existingBookACar = optionalBookACar.get();
            if (Objects.equals(status, "Approve"))
                existingBookACar.setBookCarStatus(BookCarStatus.APPROVED);
            else
                existingBookACar.setBookCarStatus(BookCarStatus.REJECTED);
            bookACarRepository.save(existingBookACar);
            return true;
        }
        return false;
    }

    @Override
    public CarDtoList searchCar(SearchCarDto searchCarDto) {
        CarEntity carEntity = new CarEntity();
        carEntity.setBrand(searchCarDto.getBrand());
        carEntity.setType(searchCarDto.getType());
        carEntity.setTransmission(searchCarDto.getTransmission());
        carEntity.setColor(searchCarDto.getColor());
        ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll()
                .withMatcher("brand", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("type", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("transmission", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("color", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
        Example<CarEntity> carExample = Example.of(carEntity,exampleMatcher);
        List<CarEntity> carEntities = carRepository.findAll(carExample);
        CarDtoList carDtoList = new CarDtoList();
        carDtoList.setCarDtoList(carEntities.stream().map(car -> carMapper.toDto(car)).collect(Collectors.toList()));
        return carDtoList;
    }

}
