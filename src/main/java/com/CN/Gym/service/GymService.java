package com.CN.Gym.service;


import com.CN.Gym.dto.GymDto;
import com.CN.Gym.exception.GymNotFoundException;
import com.CN.Gym.exception.UserNotFoundException;
import com.CN.Gym.model.Gym;
import com.CN.Gym.model.User;
import com.CN.Gym.repository.GymRepository;
import com.CN.Gym.repository.UserRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GymService {

    /*
        This is the service class for Gym, you need to complete the class by doing the following:
        a. Use appropriate annotations.
        b. Complete the methods given below.
        c. Autowire the necessary dependencies.
     */
	@Autowired
    private GymRepository gymRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Gym> getAllGyms() {   
    	   return gymRepository.findAll();
    }

     public Gym getGymById(Long id) {
         return gymRepository.findById(id)
                 .orElseThrow(() -> new GymNotFoundException("Gym not found with id " + id));
    
    }

    public void deleteGymById(Long id) {        
    	 
           gymRepository.deleteById(id);
    }

    public void updateGym(GymDto gymDto, Long id) {
//    	  Gym existingGym = gymRepository.findById(id)
//                  .orElseThrow(() -> new GymNotFoundException("Gym not found with id " + id));
    	Gym existingGym = getGymById(id);
          existingGym.setName(gymDto.getName());
          existingGym.setAddress(gymDto.getAddress());
          existingGym.setContactNo(gymDto.getContactNo());
          existingGym.setMembershipPlans(gymDto.getMembershipPlans());
          existingGym.setFacilities(gymDto.getFacilities());

         gymRepository.save(existingGym);
    }

    public void createGym(GymDto gymDto) {
    	 Gym gym = new Gym();
         gym.setName(gymDto.getName());
         gym.setAddress(gymDto.getAddress());
         gym.setContactNo(gymDto.getContactNo());
         gym.setMembershipPlans(gymDto.getMembershipPlans());
         gym.setFacilities(gymDto.getFacilities());

         gymRepository.save(gym);
    }

    public void addMember(Long userId, Long gymId) {
    	 Gym gym = gymRepository.findById(gymId)
                 .orElseThrow(() -> new GymNotFoundException("Gym not found with id " + gymId));
         User user = userRepository.findById(userId)
                 .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId));

         List<User> members= gym.getMembers();
         members.add(user);
         gym.setMembers(members);
         user.setGym(gym);
         
         gymRepository.save(gym);
         userRepository.save(user);
    }

    public void deleteMember(Long userId, Long gymId) {
    	Gym gym = gymRepository.findById(gymId)
                .orElseThrow(() -> new GymNotFoundException("Gym not found with id " + gymId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId));

        
        if(gym.getMembers().contains(user)){
            user.setGym(null);
            gym.getMembers().remove(user);
            gymRepository.save(gym);
            userRepository.save(user);
        }
        
//        gym.getMembers().remove(user);
//        gymRepository.save(gym);
    }
}
