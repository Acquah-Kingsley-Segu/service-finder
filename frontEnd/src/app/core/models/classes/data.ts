import {
  FaqData,
  ServiceItemData,
  carouselData,
} from '../interface/static-data';

export class Data {
  serviceItems: ServiceItemData[] = [
    {
      serviceImg:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/electricalHelp.png',
      serviceName: 'Electrical Help',
      serviceRange: 'Pricing starts at $40',
    },
    {
      serviceImg:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/plumbing.png',
      serviceName: 'Plumbing Repairs',
      serviceRange: 'Pricing starts at $40',
    },
    {
      serviceImg:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/Appliance.png',
      serviceName: 'Appliance Installation',
      serviceRange: 'Pricing starts at $40',
    },
    {
      serviceImg:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/home.png',
      serviceName: 'Home and Apartment Cleaning',
      serviceRange: 'Pricing starts at $40',
    },
    {
      serviceImg:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/help.png',
      serviceName: 'Help Moving',
      serviceRange: 'Pricing starts at $40',
    },
    {
      serviceImg:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/pest.png',
      serviceName: 'Pest Control',
      serviceRange: 'Pricing starts at $40',
    },
  ];

  faqItem: FaqData[] = [
    {
      faqId: 1,
      faqTitle: 'Where can I watch?',
      faqBody:
        'Nibh quisque suscipit fermentum netus nulla cras porttitor euismod nulla. Orci, dictumst nec aliquet id ullamcorper venenatis. ',
    },
    {
      faqId: 2,
      faqTitle: 'Mauris id nibh eu fermentum mattis purus?',
      faqBody:
        'Nibh quisque suscipit fermentum netus nulla cras porttitor euismod nulla. Orci, dictumst nec aliquet id ullamcorper venenatis. ',
    },
    {
      faqId: 3,
      faqTitle: 'Eros imperdiet rhoncus?',
      faqBody:
        'Nibh quisque suscipit fermentum netus nulla cras porttitor euismod nulla. Orci, dictumst nec aliquet id ullamcorper venenatis. ',
    },
    {
      faqId: 4,
      faqTitle: 'Fames imperdiet quam fermentum?',
      faqBody:
        'Nibh quisque suscipit fermentum netus nulla cras porttitor euismod nulla. Orci, dictumst nec aliquet id ullamcorper venenatis. ',
    },
  ];

  carouselData: carouselData[] = [
    {
      personImage:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/OwenHunt.png',
      personName: 'Owen Douche Hunt',
      testimonialBody:
        'Amet minim mollit non deserunt ullamco est sit aliqua dolor do amet sint. Velit officia consequat duis enim velit mollit. Exercitation veniam consequat sunt nostrud amet. Amet minim mollit non deserunt ullamco est sit aliqua dolor do amet sint. Velit officia consequat duis enim velit mollit. Exercitation veniam consequat sunt nostrud amet.',
    },
    {
      personImage:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/Isabella.png',
      personName: 'Isabella Stephens',
      testimonialBody:
        'Amet minim mollit non deserunt ullamco est sit aliqua dolor do amet sint. Velit officia consequat duis enim velit mollit. Exercitation veniam consequat sunt nostrud amet. Amet minim mollit non deserunt ullamco est sit aliqua dolor do amet sint. Velit officia consequat duis enim velit mollit. Exercitation veniam consequat sunt nostrud amet.',
    },
    {
      personImage:
        'https://plagiarism-media.s3.eu-west-1.amazonaws.com/Zola.png',
      personName: 'Zola Shepherd',
      testimonialBody:
        'Amet minim mollit non deserunt ullamco est sit aliqua dolor do amet sint. Velit officia consequat duis enim velit mollit. Exercitation veniam consequat sunt nostrud amet. Amet minim mollit non deserunt ullamco est sit aliqua dolor do amet sint. Velit officia consequat duis enim velit mollit. Exercitation veniam consequat sunt nostrud amet.',
    },
  ];


  // Error Messages
  checkPassword: string = 'Check Your Password';
  passwordNonMatch: string = ' Password does not march';

  // Success Messages
  welcomeBack: string = 'You are welcome Back';
  thankYouCheckMail: string =
    'Thank you for registering. Kindly check your email for a link to verify your account.';
  verifyYourMail: string = 'Verify your email';

}
