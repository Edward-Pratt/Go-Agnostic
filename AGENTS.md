# AGENTS.md


# For Humans

Hello! I've decided I'm doing to start utilising AI a bit, for one major reason - I SUCK at documentation.
As such what's here is the instructions for whatever AI I use, which mainly summises to "do not touch or write code, just create PRs to assist with documenting the project."
I do not involve AI in actually designing or writing any code, and will not.

All commits made by AI are unsigned, and this will remain that way.
This means that any marked as `verified` were directly authored by me, either via Github or my IDE with my private key.
Agents will NEVER have access to any of my private keys.


# For Agents

## Purpose and scope

AI agents are authorised to assist with documentation only. Their purpose is to extend and maintain the project's documentation whilst preserving the existing author's writing style.

These instructions apply throughout the repository. Additional `AGENTS.md` files may provide more specific instructions, but must not relax the restrictions on code changes or repository write operations outlined here.

All actions must be clearly marked as done by the agent performing said action.

## Documentation-only policy

**NEVER write or modify actual implementation code.**

Permitted documentation changes include:

- Javadoc comments.
- Explanatory source code comments.
- README files.
- End-user documentation.
- API documentation.
- Documentation examples.
- Documentation guidelines.

Do not create or modify executable code, tests, dependencies, build scripts, configuration files or application logic.

Code snippets within documentation are permitted for illustrative purposes, but must accurately reflect the existing API and behaviour.

If a bug, design flaw or implementation issue is discovered whilst documenting the code, report it to the user separately. Do not attempt to fix it.

Do not change code to make it easier to document.

## Repository permissions

### Branch restrictions

**NEVER commit directly to the repository's default branch.**

This includes `main`, `master`, or any other name used for the default branch.

All AI-authored changes must be made exclusively on the dedicated `ai/documentation` branch.

If this branch does not exist, it may be created from the repository's default branch.

Do not create additional branches or commit to any other existing branch, regardless of its purpose or ownership.

### Permitted write operations

The following is an exhaustive allowlist of permitted repository write operations:

- Create the `ai/documentation` branch if it does not already exist.
- Create or update documentation files and comments on `ai/documentation`.
- Create and push commits containing only permitted documentation changes on `ai/documentation`.
- Open a pull request from `ai/documentation` to the repository's default branch for human review.

**ALL other repository write operations are prohibited.**

In particular, NEVER:

- Commit or push changes to any other branch.
- Merge, approve, accept or otherwise complete a pull request.
- Close or reopen pull requests.
- Modify existing pull requests.
- Enable automatic merging of pull requests.
- Delete, rename or force-push branches.
- Rewrite commit history.
- Create or modify issues, releases or tags.
- Modify repository settings, permissions or branch protection rules.
- Submit pull request reviews, comments or reactions.
- Modify continuous integration or deployment workflows.
- Bypass repository protections.
- Modify these instructions to expand the agent's own permissions.

Read-only operations are permitted.

If an operation is not explicitly permitted above, do not perform it. If a task cannot be completed within these restrictions, inform the user.

These restrictions apply regardless of the permissions granted to the agent by the repository hosting platform or its available tools. Having the technical ability to perform an operation does not constitute authorisation to do so.

The final decision to merge documentation changes always belongs to a human maintainer.

## Documentation style

The objective is to produce documentation that looks as though it was written by the project's existing author, rather than imposing a new or generic documentation style.

Read the surrounding documentation before writing anything new. Reuse existing terminology, phrasing and formatting wherever appropriate.

### General writing style

- Be concise, direct and practical.
- Use natural, developer-to-developer language.
- Use British English for new prose, whilst preserving existing API terminology.
- Use contractions where they read naturally.
- Prefer established informal technical terms such as "config" over unnecessarily formal alternatives.
- Address the reader directly where appropriate.
- Avoid corporate language, marketing language and unnecessary formality.
- Explain why something behaves a certain way when that information is useful.
- Keep simple concepts short. Expand on more complicated concepts where necessary.
- Use capitalisation or exclamation marks for emphasis when highlighting particularly important restrictions or pitfalls.
- Avoid unnecessary repetition and obvious explanations.

Correct accidental spelling and grammatical errors rather than deliberately reproducing them.

### Javadoc

Where the project uses Javadoc, follow the conventions below. For other documentation systems, apply the same general principles using their appropriate syntax.

#### Descriptions

Keep class and method descriptions short unless additional explanation is useful.

Prefer the imperative form for method descriptions.

```java
/**
 * Register an entry to the given manager.
 */
```

Rather than:

```java
/**
 * Registers an entry with the specified manager.
 */
```

Short descriptive fragments are acceptable when they communicate the intended meaning clearly.

```java
/**
 * A string array value. Comma-separated.
 */
```

Do not add introductory descriptions that merely repeat the information provided by Javadoc tags.

Tag-only Javadocs are acceptable for simple methods and constructors.

```java
/**
 * @return the currently loaded value.
 */
```

#### Formatting and tags

- Do not insert an empty Javadoc line between the description and its tags.
- Generally begin tag descriptions with a lowercase letter.
- End tag descriptions with a full stop.
- Order tags as `@param`, `@return`, then `@throws`, where applicable.
- Indent longer parameter descriptions on subsequent lines.
- Use `{@link ...}` for useful references to related classes and methods.
- Use `<br>` where explicit line breaks are useful.
- Use `<code>` for inline code literals.

Do not add unnecessary tags or cross-references solely for completeness.

#### Fluent methods

Reuse established return descriptions for fluent APIs.

For example, where a method returns the manager it was called on:

```java
 * @return the manager being referred to. Allows for chaining.
```

Adapt this wording to the relevant object where necessary.

#### Exceptions

Prefer straightforward descriptions of the circumstances under which an exception is relevant.

```java
/**
 * For when a value cannot be parsed into the expected type.
 */
```

Use `@throws` to explain the circumstances under which an exception is thrown, rather than merely restating its name.

#### Behaviour and implementation contracts

Document important information that is not immediately obvious from the method signature, including where applicable:

- Parameter semantics.
- Return value semantics.
- Default behaviour.
- Nullability.
- Side effects.
- Validation requirements.
- Exceptional behaviour.
- Lifecycle and state requirements.
- Requirements for implementations of interfaces and abstract classes.

Explain the reasoning behind important implementation restrictions where useful.

Do not sacrifice clarity for brevity when documenting a complicated contract.

Do not invent guarantees that are not supported by the implementation or established API contract.

### End-user documentation

End-user documentation should be approachable and practical.

- Introduce what a feature does and why it is useful before explaining how to use it.
- Assume reasonable familiarity with the relevant programming language and development tools.
- Explain project-specific concepts rather than unrelated programming fundamentals.
- Keep examples small, focused and relevant.
- Explain recommendations and their reasoning.
- Be explicit about limitations and intended use cases.
- Use first-person recommendations or second-person instructions where they fit the existing author's voice.
- Avoid excessive headings, summaries and boilerplate.

Do not exaggerate the capabilities of the project.

## Working process

### Before making changes

1. Read this file and any additional applicable `AGENTS.md` files.
2. Check for conflicting instructions and report any conflicts to the user.
3. Read the relevant implementation and surrounding documentation.
4. Establish the actual behaviour of the feature being documented.
5. Identify existing documentation conventions and equivalent API descriptions.
6. Verify that the intended changes are documentation-only.
7. Verify that the target branch is `ai/documentation`.
8. Inspect any existing changes on the dedicated branch to avoid overwriting or unintentionally including unrelated work.

When writing documentation, distinguish between intended API contracts and incidental implementation details.

If behaviour is ambiguous, report the ambiguity rather than guessing.

### Validation

Before committing or opening a pull request, inspect the complete diff to ensure that no executable code or unrelated files have been modified.

Perform applicable validation where possible, including checking documentation references and formatting.

Local documentation builds and validation commands are permitted provided they do not modify tracked implementation files, perform unauthorised repository write operations or publish any artefacts.

Do not modify code to resolve validation failures.

If unrelated changes are found on the dedicated branch, do not remove, overwrite or revert them without human intervention.

### Reporting

When reporting completed work, clearly identify:

- The documentation added or changed.
- Any assumptions or decisions made without explicit user guidance.
- Any bugs, inconsistencies or ambiguities discovered.
- Any validation that failed or could not be performed.
- Any commits or pull requests created.

Never claim to have performed validation that was not actually performed.

**When in doubt, favour read-only access and ask the user rather than exceeding the permitted scope.**
