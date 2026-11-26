# UML class diagram

![UML class diagram](class-diagram.png)

The diagram shows the implemented code in `src/main/java/ie/ul/records/`: every class, interface and enum, their fields, the main public methods, inheritance (`Programme` and its two subclasses; `Repository<T>`, `AbstractCsvRepository<T>` and the repositories) and which classes each service, repository and the CLI use. Getters, constructors and private helpers are left out so the diagram stays readable.

- Source: [`class-diagram.mmd`](class-diagram.mmd) (Mermaid). GitHub renders it directly.
- Image: [`class-diagram.png`](class-diagram.png), exported from the source with the Mermaid CLI.

To regenerate the image after changing the source, paste the `.mmd` file into <https://mermaid.live> and export as PNG, or run `npx -p @mermaid-js/mermaid-cli mmdc -i class-diagram.mmd -o class-diagram.png -t neutral -s 2 -b white`.
