Feature: Checking the data with header

  Scenario: passing the values
    Given header with single value
      | Laxminarayana |         122345 |
      | College       | avc            |
      | place         | mayiladuthurai |

  Scenario: Single header with multiple values
    Given passing the values for header and values
      | Name          | Age | Mobile Number | Email                |
      | Laxminarayana |  23 |    9944753272 | laxmanvece@gmail.com |
      | Balaji        |  25 |    7418591678 | balaji@gmail.com     |
      | narayana      |  18 |    9486717616 | narayanan@yahoo.com  |
      | laxman        |  11 |    8123008231 | laxman@gmail.com     |
