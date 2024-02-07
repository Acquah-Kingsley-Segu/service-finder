export interface DataResponse {
  status: {
    code: number;
    message: string;
  };
  data: {
    user: {
      uuid: string;
      fullName: string;
      email: string;
      phoneNumber: string;
    };
    token: string;
  };
}
