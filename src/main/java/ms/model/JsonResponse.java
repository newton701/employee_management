package ms.model;

import lombok.Data;

@Data
public class JsonResponse {
    private String token;
    private String username;
    private long expiredTime;
}
