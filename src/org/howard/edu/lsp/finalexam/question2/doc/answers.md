The design patterns used were the Singleton and Factory Method patterns

**Singleton**
DocumentRegistry has a private constructor, a private static final INSTANCE
field, and a public static getInstance() method. Application code cannot call
`new DocumentRegistry()`, so exactly one instance exists. Every generator
reaches it through `DocumentRegistry.getInstance()` inside
`DocumentGenerator.generate()`, so all generators share one count.

**Factory Method**
DocumentGenerator is the abstract creator. It declares the factory method
`protected abstract Document createDocument()`. PdfDocumentGenerator,
WordDocumentGenerator, and TextDocumentGenerator override it to return
PdfDocument, WordDocument, and TextDocument. These implement the Document
interface (the product), whose `generate()` method returns the original
message strings.

These patterns were chosen for the following reasons:
- Factory Method removes the type conditional. Choosing a document type is now
  done by choosing a subclass, so polymorphism replaces the if/else chain.
- It meets the open/closed requirement: a new type is added by writing new
  classes, with no edits to existing generators.
- A Simple Factory was rejected because its switch would need editing for each
  new type.
- Singleton is the direct way to guarantee one registry that application code
  cannot duplicate. The instance is created eagerly, which makes it
  thread-safe without synchronization.
- Putting `recordDocument()` after `document.generate()` in the base class
  means the count increments exactly once per successful generation, and
  never on failure.

They work together in the following way:
DocumentGenerator.generate() uses Factory Method to obtain a Document, calls
it, and then records the result in the Singleton DocumentRegistry. The factory
decides what is created, and the Singleton ensures that every creator, however
many exist, updates the same shared count.

## Adding HTML and CSV 
**Add (no existing class modified):**
- `HtmlDocument implements Document`, with `generate()` returning the HTML message.
- `CsvDocument implements Document`, with `generate()` returning the CSV message.
- `HtmlDocumentGenerator extends DocumentGenerator`, overriding
  `createDocument()` to return `new HtmlDocument()`.
- `CsvDocumentGenerator extends DocumentGenerator`, overriding
  `createDocument()` to return `new CsvDocument()`.

**Modify:**  
Only client code that wants to use the new formats changes, to instantiate the new generator classes. Optionally, tests could be added for
the new generators to DocumentGeneratorTest.