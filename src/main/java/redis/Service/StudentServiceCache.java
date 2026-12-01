package redis.Service;


import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@CacheConfig(
        cacheManager = "secondCacheManager" ,
        cacheNames = "students" ,
        keyGenerator = "empKeyGenerator",
        cacheResolver = "dynamicResolverCache"
)
@Service
public class StudentServiceCache {


    @Cacheable
    @CachePut
    public String oprStudent(int studentId , String name ) {
        return "Student => " + studentId + " : " + name ;
    }



}
