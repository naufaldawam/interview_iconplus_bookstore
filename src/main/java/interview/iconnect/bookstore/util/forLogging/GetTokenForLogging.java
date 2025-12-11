package interview.iconnect.bookstore.util.forLogging;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class GetTokenForLogging {

    public String getToken() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder
                    .getRequestAttributes();
            if (attributes != null) {
                return attributes.getRequest().getHeader("Authorization");
            }
            return "No-Token";
        } catch (Exception e) {
            return "No-Token";
        }
    }
    
}
