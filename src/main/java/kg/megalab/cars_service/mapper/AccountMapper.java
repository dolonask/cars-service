package kg.megalab.cars_service.mapper;

import kg.megalab.cars_service.model.Account;
import kg.megalab.cars_service.model.dto.AccountDto;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountDto accountToAccountDto(Account account) {
        AccountDto accountDto = new AccountDto();
        accountDto.setId(account.getId());
        accountDto.setLogin(account.getLogin());
        accountDto.setPassword(account.getPassword());
        return accountDto;
    }

}
