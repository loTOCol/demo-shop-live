// CommitLog presentation-only regression fixture. Synthetic examples, never imported by the shop.
// The five independent functions intentionally demonstrate source-code bugs.
import { ref, computed, reactive, watch } from 'vue';

export function updateCartLimit() {
  const limit = 3;
  limit = 5; // immutable variable reassignment
}

export function replaceCartState() {
  const cart = ref(0);
  cart = ref(1); // assigns to the const ref rather than its value
}

export function updateReadOnlyTotal() {
  const total = computed(() => 100);
  total.value = 200; // getter-only computed cannot be written
}

export function createQuantityState() {
  return reactive(1); // primitive cannot become a reactive object
}

export function watchQuantity() {
  watch(1, () => {}); // invalid watch source
}
