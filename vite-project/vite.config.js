import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue()],
    server: {
        port: 8000,
        proxy: {
            '/api': {
                target: 'http://134.175.223.28:8081',
                changeOrigin: true,
                cookiePathRewrite: {'/api': ''}
            }
    }
    }
})
