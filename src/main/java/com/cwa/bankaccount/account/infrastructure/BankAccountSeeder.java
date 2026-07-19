package com.cwa.bankaccount.account.infrastructure;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.cwa.bankaccount.account.domain.AccountStatus;
import com.cwa.bankaccount.account.domain.AccountType;
import com.cwa.bankaccount.account.domain.BankAccount;
import com.cwa.bankaccount.account.domain.Currency;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Alternative to {@code docker/mongo-init/init-bank-accounts.js}: seeds the same
 * sample data through the application itself rather than relying on the
 * mongo container's first-boot init scripts.
 */
@Slf4j
@Component
@Profile({"local", "docker"})
@RequiredArgsConstructor
class BankAccountSeeder implements CommandLineRunner {

    private final BankAccountRepository repository;

    @Override
    public void run(String... args) {
        long existing = repository.count();
        if (existing > 0) {
            log.info("Skipping bank account seeding, {} account(s) already present", existing);
            return;
        }

        List<BankAccount> accounts = sampleAccounts();
        repository.saveAll(accounts);
        log.info("Seeded {} sample bank accounts", accounts.size());
    }

    private List<BankAccount> sampleAccounts() {
        return List.of(
                account("DE89370400440532013000", "Anna Müller", "15234.50", Currency.EUR,
                        AccountType.CHECKING, AccountStatus.ACTIVE, 210),
                account("FR7630006000011234567890189", "Julien Bernard", "45210.00", Currency.EUR,
                        AccountType.SAVINGS, AccountStatus.ACTIVE, 320),
                account("ES9121000418450200051332", "Carmen Ruiz", "320.75", Currency.EUR,
                        AccountType.CHECKING, AccountStatus.SUSPENDED, 250),
                account("GB29NWBK60161331926819", "Oliver Smith", "8760.20", Currency.GBP,
                        AccountType.CHECKING, AccountStatus.ACTIVE, 190),
                account("GB94BARC20201530093459", "Emily Clarke", "152300.00", Currency.GBP,
                        AccountType.SAVINGS, AccountStatus.ACTIVE, 400),
                account("GB33BUKB20201555555555", "Harry Jones", "0.00", Currency.GBP,
                        AccountType.CHECKING, AccountStatus.CLOSED, 600),
                account("1023456789", "John Carter", "4250.10", Currency.USD,
                        AccountType.CHECKING, AccountStatus.ACTIVE, 280),
                account("4056789123", "Sarah Johnson", "98450.35", Currency.USD,
                        AccountType.SAVINGS, AccountStatus.ACTIVE, 460),
                account("3092837465", "Michael Brown", "120.00", Currency.USD,
                        AccountType.CHECKING, AccountStatus.SUSPENDED, 340),
                account("5081726354", "Linda Davis", "0.00", Currency.USD,
                        AccountType.SAVINGS, AccountStatus.CLOSED, 500),
                account("DE12500105170648489890", "Klaus Weber", "6789.00", Currency.EUR,
                        AccountType.SAVINGS, AccountStatus.SUSPENDED, 330),
                account("FR1420041010050500013M02606", "Sophie Martin", "0.00", Currency.EUR,
                        AccountType.CHECKING, AccountStatus.CLOSED, 700),
                account("GB15MIDL40051512345678", "Amelia Turner", "0.00", Currency.GBP,
                        AccountType.SAVINGS, AccountStatus.CLOSED, 650),
                account("6081234567", "Robert Wilson", "2300.00", Currency.USD,
                        AccountType.CHECKING, AccountStatus.ACTIVE, 160),
                account("IT60X0542811101000000123456", "Marco Rossi", "7600.40", Currency.EUR,
                        AccountType.CHECKING, AccountStatus.ACTIVE, 440),
                account("IT28W8000000292100645211151", "Giulia Bianchi", "54200.00", Currency.EUR,
                        AccountType.SAVINGS, AccountStatus.ACTIVE, 520),
                account("NL91ABNA0417164300", "Sanne de Vries", "890.15", Currency.EUR,
                        AccountType.CHECKING, AccountStatus.SUSPENDED, 270),
                account("GB08HLFX11016111111111", "Jack Taylor", "3120.60", Currency.GBP,
                        AccountType.CHECKING, AccountStatus.ACTIVE, 230),
                account("7092345678", "Patricia Moore", "21000.00", Currency.USD,
                        AccountType.SAVINGS, AccountStatus.ACTIVE, 480),
                account("NL02RABO0123456789", "Bram Jansen", "12045.90", Currency.EUR,
                        AccountType.SAVINGS, AccountStatus.ACTIVE, 240));
    }

    private BankAccount account(String accountNumber, String ownerName, String balance, Currency currency,
            AccountType accountType, AccountStatus status, long ageInDays) {
        Instant createdAt = Instant.now().minus(ageInDays, ChronoUnit.DAYS);
        return BankAccount.builder()
                .accountNumber(accountNumber)
                .ownerName(ownerName)
                .balance(new BigDecimal(balance))
                .currency(currency)
                .accountType(accountType)
                .status(status)
                .createdAt(createdAt)
                .updatedAt(createdAt)
                .build();
    }
}
