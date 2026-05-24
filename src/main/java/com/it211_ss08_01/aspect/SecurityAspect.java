package com.it211_ss08_01.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
        execution(* com.it211_ss08_01.service.ProductService.deleteProduct(..))
        && args(id, username, role)
    """)
    public void checkDeletePermission(Long id,
                                      String username,
                                      String role) {

        if (!role.equalsIgnoreCase("ADMIN")) {

            throw new SecurityException(
                    "Only ADMIN can delete product"
            );
        }
    }
}