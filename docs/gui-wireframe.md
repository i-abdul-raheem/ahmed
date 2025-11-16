# GUI Wireframe (Sprint 3)

```
+----------------------------------------------------------+
| SpareBB Booking Console                                  |
|                                                          |
| [List of items showing title — status (ListView)]        |
|                                                          |
| ------------------------------------------------------   |
| | Details pane shows selected listing text           |   |
| ------------------------------------------------------   |
|                                                          |
| [User dropdown] [Book button] [Release button]           |
|                                                          |
| Status: <last action message>                            |
+----------------------------------------------------------+
```

Production note: data is supplied via a `DataProvider` discovered by `ServiceLoader`. If no provider is present or returns empty data, booking buttons are disabled and a status message is shown.
