/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/**/*.{html,ts}",
  ],
  theme: {
    colors: {
      transparent: 'transparent',
      current: 'currentColor',
      'white': '#ffffff',
      'black': '#000000',
      'primPurple': '#8A80DB',
      'yellow': '#FFB84D',
      'grey': '#7D7979',
<<<<<<< HEAD
      'lightGrey': '#7D797930',
      'neutral': '#474D66',
      'lightBlack': '#2D2D2D',
      'blue': '#2B76FD',
      'red': 'red',
      'lightRed': '#ffdddd',

    },
  
=======
      'lightGrey': '#7D797930'
      
    },
    screens: {
      'tablet': '768px',
      // => @media (min-width: 640px) { ... }

      'laptop': '1024px',
      // => @media (min-width: 1024px) { ... }

      'desktop': '1280px',
      // => @media (min-width: 1280px) { ... }
    },
>>>>>>> main
    extend: {},
  },
  plugins: [],
}

