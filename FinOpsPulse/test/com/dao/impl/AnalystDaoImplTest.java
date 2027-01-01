package com.dao.impl;

import com.exception.InvalidInputException;
import com.model.Budget;
import com.model.CloudAccount;
import com.model.Resource;
import com.model.Team;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

// Checks that wrong input is rejected. These tests do not use the database
public class AnalystDaoImplTest {


    AnalystDaoImpl analystDao = new AnalystDaoImpl();

    @Test
    void wrongProviderIsRejected() {
        CloudAccount account = new CloudAccount(0, "ORACLE", "my-account");
        assertThrows(InvalidInputException.class,   // passes only if this exception comes
                () -> analystDao.addCloudAccount(account));
    }

    @Test
    void emptyAccountNameIsRejected() {
        CloudAccount account = new CloudAccount(0, "AWS", "");   // name is empty
        assertThrows(InvalidInputException.class,
                () -> analystDao.addCloudAccount(account));
    }

    @Test
    void wrongResourceTypeIsRejected() {
        Resource resource = new Resource(0, "my-vm", "CAR", new CloudAccount(), null);   // CAR is not a valid type
        assertThrows(InvalidInputException.class,
                () -> analystDao.addResources(resource));
    }

    @Test
    void zeroIdIsRejected() {
        assertThrows(InvalidInputException.class,
                () -> analystDao.tagResources(0, 1));   // id cannot be 0
    }

    @Test
    void zeroLimitIsRejected() {
        Budget budget = new Budget(0, new Team(), 0, 80);   // limit cannot be 0
        assertThrows(InvalidInputException.class,
                () -> analystDao.setBudget(budget));
    }
}
