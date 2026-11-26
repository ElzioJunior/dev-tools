/**
 * Supplier with cache, reusing returned value instead of doing another call
 */

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class MemorizedSupplier<T> implements Supplier<T> {

    private T value;
    private Supplier<T> supplier;

    public MemorizedSupplier(final Supplier<T> supplier) {
        this.supplier = supplier;
    }

    @Override
    public T get() {
        return Optional.ofNullable(value)
            .orElseGet(() -> {
                value = supplier.get();

                return value;
            });
    }
}
