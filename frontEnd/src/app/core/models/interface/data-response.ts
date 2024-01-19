export interface DataResponse {
  response: {
    data: {
      user: {
        email: string;
        fullName: string;
        phoneNumber: string;
        uuid: string;
      };
      token: string;
    };
  };
  status: {
    code: number;
    message: string;
  };
}
