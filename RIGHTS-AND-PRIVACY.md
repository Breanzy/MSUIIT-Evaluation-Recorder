# Rights and privacy review

## Course-project status

The project owner has confirmed that the MSU-IIT name, logo, and evaluation-record
layout may be used for this course project. They are included only to meet the
course requirement and do not make this application an official MSU-IIT system or
authorize its use in real MSU-IIT evaluation-recording or conversion operations.

## Current rights status

No software license has been granted for this repository. In the absence of a
license, public visibility does not give other people permission to use, copy,
modify, or distribute the code. Do not add an open-source license until the relevant
copyright holders have agreed on both the license and the material it covers.

The following bundled assets are course-project context, not authorization for
operational deployment:

| Asset | Concern | Required decision before publication |
| --- | --- | --- |
| `src/main/resources/EvalRecorder/seal-02 (1).png` | MSU-IIT course-project branding | Keep the course-project/non-operational disclaimer with every distribution |
| `src/main/resources/templates/evaluation-template.xlsx` | Institutional course-project layout | Do not use it for real operational records; sanitize it before any other use |
| Application and documentation references to MSU/MSU-IIT | Could imply endorsement or official status | Keep the non-official course-project disclaimer visible |
| Source contributions | Copyright may be shared among authors or an institution/employer | Identify contributors and obtain the authority needed to license their work |

Repository publication and release distribution are both forms of sharing. The
image and template are exposed when source is published, and they are also bundled
into the packaged JAR. Review therefore cannot be deferred until a binary release.

An initial technical scan found one worksheet, no macros or external links, no
student values, generic author metadata (`User`), an old Windows NetBeans path,
institutional text, and two officials' names in the template. The PNG is a small
MSU-IIT seal asset. These findings reduce accidental-data risk but do not establish
permission to redistribute either asset.

This document records risks and operational checks; it is not legal advice.

## Student-data risk

Raw records and generated evaluations can contain directly identifying and
education-related data, including names, student numbers, course history, grades,
thesis information, and training details. Treat all such files as sensitive,
regardless of whether the repository is private.

Required handling rules:

- Keep real inputs and outputs outside the repository directory.
- Never commit, attach, or paste them into GitHub commits, issues, pull requests,
  Actions artifacts, discussions, screenshots, logs, or example documentation.
- Use invented names, IDs, subjects, and grades for tests and demonstrations. A
  changed name alone is not sufficient anonymization if the remaining record can
  identify a student.
- Share records only through institution-approved storage and access controls, and
  retain them only as long as the applicable policy requires.
- Review workbook properties, comments, hidden sheets/rows/columns, formulas,
  external links, embedded objects, and revision metadata before treating any
  workbook as a safe sample or template.
- Manually review generated evaluations before official use; the program encodes
  legacy rules and is not a substitute for authorized academic review.

The repository ignores working spreadsheet formats by default and makes a narrow
exception for the packaged template. `.gitignore` does not protect a file that was
already committed, force-added, renamed, archived, or pasted into another file.

## Before every commit

1. Run `git status --short` and inspect every path.
2. Run `git diff --cached --stat` and `git diff --cached` before committing.
3. Confirm that the only `.xlsx` file staged is the reviewed application template.
4. Search staged documentation and source for real names, student IDs, local file
   paths, credentials, tokens, and record content.
5. Confirm that no build output, logs, screenshots, or archives contain sensitive
   material.

## If data is committed accidentally

1. Stop sharing and do not rely on a follow-up deletion commit; Git retains history.
2. Restrict or take the repository offline if possible.
3. Notify the institution's authorized privacy/security contact and project owner,
   following the applicable incident-response process.
4. Remove the data from all Git history, forks, cached artifacts, releases, and
   other copies using an approved remediation process.
5. Reassess access and notification obligations before republishing.

Do not post the sensitive material itself while asking for cleanup help.

## Public-release checklist

- [ ] Confirm who owns the application source and each contribution.
- [ ] Choose a license with all relevant rights holders, or explicitly keep the
  repository non-public and unlicensed.
- [x] Document the owner's approval for course-project use of the MSU-IIT logo and
  template, and state that this is not an official operational system.
- [ ] Inspect and remove workbook/image metadata and hidden content not needed at
  runtime.
- [ ] Confirm the project name and interface do not imply unapproved endorsement.
- [ ] Use only synthetic data in tests, examples, screenshots, and documentation.
- [ ] Scan the entire Git history—not just the current files—for student data and
  credentials.
- [ ] Have an authorized owner approve the exact first public commit.
