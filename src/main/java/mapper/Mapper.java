package mapper;

import com.s1.arch.utilities.ObjectId;
import com.s1.arch.utilities.S1Date;
import java.util.List;
import org.apache.ibatis.annotations.Param;


public interface Mapper {

    Long getCount(
            @Param("customerOid") ObjectId customerOid,
            @Param("userPrincipalOid") ObjectId userPrincipalOid,
            @Param("fromDate") S1Date fromDate,
            @Param("toDate") S1Date toDate,
            @Param("includeAchPayments") boolean includeAchPayments,
            @Param("includeWirePayments") boolean includeWirePayments,
            @Param("includeTransferPayments") boolean includeTransferPayments,
            @Param("includeIPPayments") boolean includeIPPayments,
            @Param("paymentTypes") List<Integer> paymentTypes,


            @Param("isPPDCrEntitled") boolean isPPDCrEntitled,
            @Param("isPPDDrEntitled") boolean isPPDDrEntitled,
            @Param("isCCDCrEntitled") boolean isCCDCrEntitled,
            @Param("isCCDDrEntitled") boolean isCCDDrEntitled,
            @Param("isCTXEntitled") boolean isCTXEntitled,
            @Param("isIATDrEntitled") boolean isIATDrEntitled,
            @Param("isIATCrEntitled") boolean isIATCrEntitled,
            @Param("isDOMIATCrEntitled") boolean isDOMIATCrEntitled,
            @Param("isDOMIATDrEntitled") boolean isDOMIATDrEntitled,
            @Param("transferTypes") List<Integer> transferTypes,
            @Param("viewOnlyReport") boolean viewOnlyReport,
            @Param("reportKy") ObjectId reportKy,
            @Param("dateType") int dateType,
            @Param("isBasicACHEnabled") Boolean isBasicACHEnabled,

            @Param("token") int token,
            @Param("dbType") String dbType

    );

}

