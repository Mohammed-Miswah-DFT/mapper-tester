package mapper;

import com.s1.arch.utilities.ObjectId;
import com.s1.arch.utilities.S1Date;
import model.User;
import java.util.List;
import org.apache.ibatis.annotations.Param;


public interface UserMapper {
    Long getAllUsers(@Param("isPPDCrEntitled") boolean isPPDCrEntitled,
                           @Param("isPPDDrEntitled") boolean isPPDDrEntitled,
                           @Param("isCCDCrEntitled") boolean isCCDCrEntitled,
                           @Param("isCCDDrEntitled") boolean isCCDDrEntitled,
                           @Param("isIATCrEntitled") boolean isIATCrEntitled,
                           @Param("isIATDrEntitled") boolean isIATDrEntitled,
                           @Param("isDOMIATCrEntitled") boolean isDOMIATCrEntitled,
                           @Param("isDOMIATDrEntitled") boolean isDOMIATDrEntitled,
                           @Param("paymentTypes") List<Integer> paymentTypes,
                           @Param("includeWirePayments") boolean includeWirePayments,
                           @Param("includeTransferPayments") boolean includeTransferPayments,
                           @Param("includeAchPayments") boolean includeAchPayments,
                           @Param("userPrincipalOid") ObjectId userPrincipalOid,
                           @Param("customerOid") ObjectId customerOid,
                           @Param("fromDate") S1Date fromDate,
                           @Param("toDate") S1Date toDate,
                           @Param("transferTypes") List<Integer> transferTypes,
                           @Param("includeIPPayments") boolean includeIPPayments
                           );
}
