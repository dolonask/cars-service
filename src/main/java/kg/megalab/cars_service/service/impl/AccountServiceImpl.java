package kg.megalab.cars_service.service.impl;

import kg.megalab.cars_service.model.Account;
import kg.megalab.cars_service.model.dto.AccountCreateDto;
import kg.megalab.cars_service.repo.AccountRepo;
import kg.megalab.cars_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepo accountRepo;
    @Override
    public Account save(AccountCreateDto accountCreateDto) {
        Account account = accountCreateDtoToAccount(accountCreateDto);
        return accountRepo.save(account);
    }

    private Account accountCreateDtoToAccount(AccountCreateDto accountCreateDto) {
        Account account = new Account();
        account.setLogin(accountCreateDto.getLogin());
        account.setPassword(accountCreateDto.getPassword());
        return account;
    }
}
