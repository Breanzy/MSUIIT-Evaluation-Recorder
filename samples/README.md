# Synthetic sample record

`anonymized-raw-record.xlsx` is a fictional, non-identifying raw input for
testing Evaluation Recorder. It is intentionally the sole spreadsheet fixture
tracked in this repository. Never replace it with a student record or commit a
generated evaluation workbook.

## What it demonstrates

- Course-code and unit values that match the application's legacy evaluation
  template where possible.
- Selected Computer Engineering course labels taken as context from MSU-IIT's
  public [course-offering page](https://msuiit.edu.ph/offices/registrar/course-offering.php?btnSearch=View+Course+Offering&department=EE%2FECE&deptcoll=SET).
- Numeric grades plus `P`, `INC`, and `5`, and a fictional elective (`CPE201`)
  to exercise the relevant converter paths.

The MSU-IIT course-offering page is not used as a source of official units or a
degree sequence here. Unit values and matching behavior are based on the
bundled legacy template, so this workbook is a compatibility/demo fixture—not
an official curriculum, prospectus, transcript, or operational record.

## Required input shape

The current reader is deliberately simple and depends on these positions:

| Requirement | Value |
| --- | --- |
| Worksheet name | `Sheet1` |
| First course row | Excel row 7 |
| Course-code column | C |
| Grade column | H |
| End of record | The first missing row after the course block |

Course records must be contiguous. Do not place a blank row, total row, or note
after the final course record because the legacy reader will attempt to parse
every non-empty row in sequence. Course codes must have a letter prefix followed
by a numeric suffix (for example, `COE101.2`).

Run `./mvnw verify` to check the fixture's reader contract automatically, then
use the steps in the repository README to create a local demo output.
