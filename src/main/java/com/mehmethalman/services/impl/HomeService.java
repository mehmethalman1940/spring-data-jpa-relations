package com.mehmethalman.services.impl;

import com.mehmethalman.dto.DtoHome;
import com.mehmethalman.dto.DtoRoom;
import com.mehmethalman.entites.Home;
import com.mehmethalman.entites.Room;
import com.mehmethalman.repository.HomeRepository;
import com.mehmethalman.services.IHomeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomeService implements IHomeService {
    @Autowired
    private HomeRepository homeRepository;

    @Override
    public DtoHome findHomeById(Long id) {
        DtoHome dtoHome = new DtoHome();
        Optional<Home> optionalHome = homeRepository.findById(id);

        if (optionalHome.isEmpty()){
            return  null;
        }
        Home dbHome = optionalHome.get();

        List<Room> dbRoom = optionalHome.get().getRoom();

        BeanUtils.copyProperties(dbHome, dtoHome);
        if (dbRoom != null && !dbRoom.isEmpty()){
            for (Room room: dbRoom){
                DtoRoom dtoRoom = new DtoRoom();
                BeanUtils.copyProperties(room, dtoRoom);
                dtoHome.getRoom().add(dtoRoom);
            }
        }
        return dtoHome;
    }
}
