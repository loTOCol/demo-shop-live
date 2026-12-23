<!-- Synthetic source-analysis fixture. Not imported or mounted by the shop. -->
<script setup>
import { computed, reactive, ref, watch } from 'vue'
const price = ref(1000)
const doubled = computed(() => price.value * 2)
function invalidTotalUpdate() {
  doubled.value = 5000
}
const invalidState = reactive(30)
const quantity = ref(1)
watch(quantity.value, () => {})
</script>

<template>
  <p>Presentation-only fixture</p>
</template>