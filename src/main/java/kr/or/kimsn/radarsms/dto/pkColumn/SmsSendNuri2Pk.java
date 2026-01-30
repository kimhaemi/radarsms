package kr.or.kimsn.radarsms.dto.pkColumn;

import java.io.Serializable;
import javax.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SmsSendNuri2Pk implements Serializable {
    private Long msg_key;
    private String msg;
}
