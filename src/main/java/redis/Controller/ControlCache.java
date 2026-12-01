package redis.Controller;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.CacheManager;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import redis.Service.ServiceCache;
import redis.Service.StudentServiceCache;

@RestController
@RequestMapping("/api/cache")
public class ControlCache {

    private final ServiceCache serviceCache ;
    private final StudentServiceCache studentServiceCache ;


    public ControlCache(ServiceCache serviceCache, StudentServiceCache studentServiceCache) {
        this.serviceCache = serviceCache;
        this.studentServiceCache = studentServiceCache;
    }

    @GetMapping("/users/{id}")
    public String getUser(@PathVariable("id") int id )  {

        return serviceCache.getUsers(id);

    }

    @GetMapping("/teachers/{tid}")
    public String getTeacher(@PathVariable("tid") int tid ){

        return serviceCache.getTeacher(tid) ;
    }

    @GetMapping("/common/{aid}")
    public String getAllByCache(@PathVariable("aid") int aid ){

        return serviceCache.getAllByCache(aid) ;
    }

    @PutMapping("/update/{kid}")
    public String update( @PathVariable("kid") int kid , @RequestParam String value ) {
        return serviceCache.updateEntity(kid , value ) ;
    }


    @GetMapping("/employee/{eid}")
    public String getEmployee(@PathVariable("eid") int aid ){

        return serviceCache.saveEmployee(aid) ;
    }

    @DeleteMapping("/delete/{id}")
    public String delete( @PathVariable("id") int id) {
       serviceCache.deleteEntity(id);
       return "deleted" +  id + " successfully " ;
    }


    @GetMapping("/kotak/add/{id}")
    public ResponseEntity<?> addUser( @PathVariable("id") int id , @RequestParam int deposit ) {
        return ResponseEntity.ok(serviceCache.updateKotakUser(id , deposit))  ;
    }


    @PutMapping("/kotak/transact/{id}")
    public String updateUser( @PathVariable("id") int id , @RequestParam int newBalance ){
        return serviceCache.updateBalance(id ,  newBalance) ;
    }



    @GetMapping("/student")
    public String addStudent ( @RequestParam int id  , @RequestParam String name) {

        String res =  studentServiceCache.oprStudent(id , name ) ;

        // debug point ;
        System.out.println("added + " + id ) ;

        return res ;
    }


    @PutMapping("/student")
    public String updateStudent ( @RequestParam int id , @RequestParam String name  ) {

        String res =  studentServiceCache.oprStudent(id , name ) ;

        // debug point ;
        System.out.println("updated + " + id ) ;

        return res ;
    }

}
