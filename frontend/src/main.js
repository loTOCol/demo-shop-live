import { createApp, h } from 'vue'
createApp({ render: () => h('main', [
  h('h1', 'Demo Shop'),
  h('img', {src: '/images/hero.jpg', width: 800, alt: '전송 크기 테스트'})
]) }).mount('#app')
