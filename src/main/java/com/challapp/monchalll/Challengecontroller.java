package com.challapp.monchalll;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
// in this class we have multiple methods to handle and manages different request
public class Challengecontroller {
        private Challengeservie challengeservie;
    // private List<Challenge> challenges = new ArrayList<>();

    public   Challengecontroller(Challengeservie challengeservie) {
        this.challengeservie = challengeservie;

        }


    // this is a method that returns and challenge
    // if the request comes with the get we will return all challenges
    @GetMapping("/challenges")
    public ResponseEntity<List<Challenge>> getAllChallenges() {

        return  new ResponseEntity<>(challengeservie.getAllChallenges(), HttpStatus.OK);

    }

// the endpoint in both the getMapping and the postMapping is same i.e  "/challenges"


    // if the request comes with the post we will add a new challenge with the same endpoint
    @PostMapping("/challenges")
    public ResponseEntity<String> addChallenge(@RequestBody Challenge challenge) {
         boolean isChallengeAdded      =      challengeservie.addChallenge(challenge);
        if(isChallengeAdded)
         return new ResponseEntity<>("challenge is added successfully", HttpStatus.CREATED);
        else
        return new ResponseEntity<>("challenge is not added succesfully", HttpStatus.BAD_REQUEST);
        }
        @GetMapping("/challenges/{month}")
        // this method returns the responses
    
        public ResponseEntity<Challenge>  getChallenge(@PathVariable String month){

        Challenge challenge = challengeservie.getChallenge(month);
        if(challenge!=null)
        return  new ResponseEntity<>(challenge, HttpStatus.OK);
        else
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/challenges/{id}")
    public ResponseEntity<String> updateChallenge(@PathVariable Long id, @RequestBody Challenge updatedChallenge) {
		boolean ischallengeupdates=challengeservie.updateChallenge(id, updatedChallenge);
		 if(ischallengeupdates)
         return new ResponseEntity<>("challenge is updates successfully", HttpStatus.CREATED);
        else
        return new ResponseEntity<>("challenge is not updated succesfully", HttpStatus.NOT_FOUND);
        
	}
}
    

