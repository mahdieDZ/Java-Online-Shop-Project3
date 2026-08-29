package ir.ac.kntu;


public class Request {
    private final RequestType requestType;
    private final String requestText;
    private final String email;
    private RequestStatus requestStatus;
    private String supportResponse;

    public Request(RequestType requestType, String requestText, String email) {
        this.requestType = requestType;
        this.requestText = requestText;
        this.email = email;
        this.requestStatus = RequestStatus.REGISTERED;
        this.supportResponse = null;
    }

    public RequestType getRequestType() {
        return requestType;
    }

    public String getRequestText() {
        return requestText;
    }

    public String getEmail() {
        return email;
    }

    public RequestStatus getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(RequestStatus requestStatus) {
        this.requestStatus = requestStatus;
    }

    public String getSupportResponse() {
        return supportResponse;
    }

    public void setSupportResponse(String supportResponse) {
        this.supportResponse = supportResponse;
    }

    public void setStatus(RequestStatus requestStatus) {
        this.requestStatus = requestStatus;
    }

    public void setReason(String reason) {
        this.supportResponse = reason;
    }

    @Override
    public String toString() {
        return "Request {" +
                "Type = " + requestType +
                ", Text = '" + requestText + '\'' +
                ", Email = '" + email + '\'' +
                ", Status = " + requestStatus +
                ", Support Response = '" + supportResponse + '\'' +
                '}';
    }
}