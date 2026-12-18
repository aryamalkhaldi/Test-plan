import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.junit.jupiter.api.Test;

class SessionRulesBR03Test {
 /** BR-03: booked + new must be 300 minutes or less. Error: WEEKLY_LIMIT_EXCEEDED. */


@Test // test 1 bellow weekly limit
     void belowWeeklyLimit() {

SessionRules accept = new SessionRules();
int booked = 200;
int newMinutes = 60;

assertDoesNotThrow( () -> accept.checkWeeklyLimit(booked,newMinutes) );
    }


@Test // test 2 exactly at weekly limit
     void exactlyAtkWeeklyLimit() {

SessionRules accept = new SessionRules();
int booked = 240;
int newMinutes = 60;

assertDoesNotThrow( () -> accept.checkWeeklyLimit(booked,newMinutes) );
    }

@Test // test 3 exceed weekly limit
     void exceedkWeeklyLimit() {

SessionRules accept = new SessionRules();
int booked = 270;
int newMinutes = 60;

RuleViolationException ex = assertThrows( RuleViolationException.class,  () -> accept.checkWeeklyLimit(booked,newMinutes) );
assertEquals("WEEKLY_LIMIT_EXCEEDED", ex.getCode()  );

    }


}



