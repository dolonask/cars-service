package kg.megalab.cars_service.service;

import kg.megalab.cars_service.model.Account;
import kg.megalab.cars_service.model.dto.AccountCreateDto;

public interface AccountService {


    Account save(AccountCreateDto accountCreateDto);
}
