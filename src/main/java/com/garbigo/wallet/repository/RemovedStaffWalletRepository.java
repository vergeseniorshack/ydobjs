// free signals: https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.repository;

import com.garbigo.wallet.entity.RemovedStaffWallet;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RemovedStaffWalletRepository extends MongoRepository<RemovedStaffWallet, String> {
}
