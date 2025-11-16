# DataProvider integration

The application no longer ships demo data. Provide users and accommodations via `DataProvider` discovered by `ServiceLoader`.

## Steps
1. Implement `com.university.sparebb.DataProvider` in your codebase, returning real users and accommodations. A default `InMemoryDataProvider` is included for local runs.
2. Add a file `META-INF/services/com.university.sparebb.DataProvider` on the classpath containing the fully qualified class name of your provider (one per line). The project already includes one pointing to `com.university.sparebb.provider.InMemoryDataProvider`.
3. Package and run the GUI or any consumer; the provider will be picked up automatically. If no provider is found or it returns empty data, booking actions remain disabled.

## Example service file
```
META-INF/services/com.university.sparebb.DataProvider
```
Contents:
```
com.example.MyDatabaseBackedProvider
```

## Notes
- You can supply multiple providers; only the first discovered is used (override the bundled in-memory provider by adding your own earlier on the classpath).
- Keep provider code free of UI logic; it should only translate your data source into domain objects. 
