import java.math.BigDecimal;
import java.math.RoundingMode;

class Bank {
    private String name;
    private int numberOfDeposits;
    private BigDecimal deposit;
    private BigDecimal interestRate;
    private boolean dataValid = true;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumberOfDeposits() {
        return this.numberOfDeposits;
    }

    public void setNumberOfDeposits(String numberOfDepositsStr) {
        try {
            int numberOfDeposits = Integer.parseInt(numberOfDepositsStr);
            this.numberOfDeposits = numberOfDeposits;
            if (numberOfDeposits <= 0) {
                dataValid = false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: число выходит за пределы допустимого диапазона int!");
            dataValid = false;
        }
    }

    public BigDecimal getDeposit() {
        return this.deposit;
    }

    public void setDeposit(String depositStr) {
        try {
            this.deposit = new BigDecimal(depositStr);
            if (deposit.compareTo(BigDecimal.ZERO) <= 0) {
                dataValid = false;
            }
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Ошибка: число выходит за пределы допустимого диапазона!");
            dataValid = false;
        }
    }

    public BigDecimal getInterestRate() {
        return this.interestRate;
    }

    public void setInterestRate(String interestRateStr) {
        try {
            this.interestRate = new BigDecimal(interestRateStr);
            if (interestRate.compareTo(BigDecimal.ZERO) < 0) {
                dataValid = false;
            }
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Ошибка: число выходит за пределы допустимого диапазона!");
            dataValid = false;
        }
    }

    public BigDecimal paymentAmount(String yearsStr) {
        if (!dataValid) {
            System.out.println("Введите только положительные числа!");
            return BigDecimal.ZERO;
        }

        try {
            int years = Integer.parseInt(yearsStr);
            if (years <= 0) {
                System.out.println("Количество лет должно быть положительным!");

                return BigDecimal.ZERO;
            }

            BigDecimal multiplier = BigDecimal.ONE.add(
                    interestRate.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP)
            );

            BigDecimal finalAmountPerDeposit = deposit.multiply(
                    multiplier.pow(years)
            );

            return finalAmountPerDeposit.multiply(
                    BigDecimal.valueOf(numberOfDeposits)
            ).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: количество лет выходит за пределы допустимого диапазона!");
            return BigDecimal.ZERO;
        } catch (ArithmeticException e) {
            System.out.println("Ошибка расчета: результат слишком большой!");
            return BigDecimal.ZERO;
        }
    }

    public static class Main {
        public static void main(String[] args) {
            Bank bank = new Bank();
            bank.setName("Сбер");

            bank.setNumberOfDeposits("3");
            bank.setDeposit("1000фытасфыш");
            bank.setInterestRate("20");

            if (bank.dataValid) {
                System.out.println("Название банка: " + bank.getName());
                System.out.println("Число депозитов: " + bank.getNumberOfDeposits());
                System.out.println("Размер депозита: " + bank.getDeposit());
                System.out.println("Процентная ставка: " + bank.getInterestRate());
                System.out.println("Общая сумма выплат спустя 2 года: " + bank.paymentAmount("2"));


            }
            else {
                System.out.println("Введите только положительные, не выходящие за предел числа!");
            }
        }
    }
}






