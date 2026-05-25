/*
 * Copyright 2002-2013 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

/**
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Michael Isvy
 * @Modified By Tanmay Ghosh
 * @Modified By Vivek Bengre
 */
@RestController
class PatientController {

    @Autowired
    PatientRepository patientRepository;

    private final Logger logger = LoggerFactory.getLogger(PatientController.class);

    @RequestMapping(method = RequestMethod.POST, path = "/patients/new")
    public String savePatient(Patients patient) {
        patientRepository.save(patient);
        return "New Patient "+ patient.getFirstName() + " Saved";
    }
     // function just to create dummy data
    @RequestMapping(method = RequestMethod.GET, path = "/patients/create")
    public String createDummyData() {
        Patients o1 = new Patients(1, "John", "Doe", "test@email.com", "some numbers");
        Patients o2 = new Patients(2, "Jane", "Doe", "jdoe@hotmail.com", "you wish");
        Patients o3 = new Patients(3, "Some", "Pleb", "thebigpleb@gmail.com", "515-345-41213");
        Patients o4 = new Patients(4, "Chad", "Champion", "Idk I'm out of ideas", "420-420-4200");
        patientRepository.save(o1);
        patientRepository.save(o2);
        patientRepository.save(o3);
        patientRepository.save(o4);
        return "Successfully created dummy data";
    }

    @RequestMapping(method = RequestMethod.GET, path = "/patients")
    public List<Patients> getAllOwners() {
        logger.info("Entered into Controller Layer");
        List<Patients> results = patientRepository.findAll();
        logger.info("Number of Records Fetched:" + results.size());
        return results;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/patients/{patientId}")
    public Optional<Patients> findOwnerById(@PathVariable("patientId") int id) {
        logger.info("Entered into Controller Layer");
        Optional<Patients> results = patientRepository.findById(id);
        return results;
    }

}
