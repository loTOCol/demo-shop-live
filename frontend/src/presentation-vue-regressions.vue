<!-- Synthetic coverage fixture; never mounted. No known code defect here. -->
<script setup>
import { computed, ref, watch } from 'vue'
const price = ref(1000)
const doubled = computed(() => price.value * 2)
watch(price, () => {})
</script>
<template><p>{{ doubled }}</p></template>