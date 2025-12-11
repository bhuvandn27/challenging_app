package com.challapp.monchalll;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

// this class has the list of challenges and all the addition we are doing on the list 
@Service
public class Challengeservie {
        private List<Challenge> challenges = new ArrayList<>();
        private Long nextid=1L;

        public Challengeservie(){
                //  Challenge challenge1= new Challenge(1L,"november","creating first backend project");                 
                    // challenges.add(challenge1);
        }


        public List<Challenge> getAllChallenges(){
            return challenges;
        }
         public boolean addChallenge( Challenge challenge) {
            if(challenge!=null){
                challenge.setId(nextid++);
                challenges.add(challenge);
                return true ;
            }   
            else
            {
                return false;
            }         
    }
        public Challenge getChallenge(String month) {
            for(Challenge challenge: challenges)//  this iterates through challenge list
            {
                if(challenge.getMonth().equalsIgnoreCase(month)) // for every challenge object we will get a id and comparing with the id we have recieved
                {
                    return challenge;
                }
            }
            return null;
        }


        public boolean updateChallenge(Long id, Challenge updatedChallenge) {
            // TODO Auto-generated method stub
             for(Challenge challenge: challenges)//  this iterates through challenge list
            {
                if(challenge.getMonth().equals(id )) // for every challenge object we will get a id and comparing with the id we have recieved
                {
                    challenge.setMonth(updatedChallenge.getMonth());
                    challenge.setDescription
                    (updatedChallenge.getDescription());

                    return true;
                    }

                }
                return false;
            }

            
}
