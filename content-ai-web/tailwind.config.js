/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{vue,ts}'],
  theme: {
    extend: {
      colors: {
        primary: '#FF2442',
        primaryHover: '#E91E3A',
        primaryLight: '#FFF1F3',
        page: '#FAFAF8',
        soft: '#F7F7F5',
        ink: '#1F1F1F',
        muted: '#666666',
      },
      boxShadow: {
        card: '0 8px 30px rgba(0, 0, 0, 0.04)',
        hover: '0 12px 36px rgba(0, 0, 0, 0.08)',
      },
      borderRadius: {
        card: '20px',
        panel: '28px',
      },
    },
  },
  plugins: [],
}
