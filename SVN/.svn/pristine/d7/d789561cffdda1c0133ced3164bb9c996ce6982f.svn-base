package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;

public enum NodeInterfaceType {

    E1(1, "e1Pin", 10, 10), E2(2, "e1Pin", 10, 10), E3(3, "e1Pin", 10, 10), E4(4, "e1Pin", 10, 10), STM1(5, "electPort", 30, 15), STM2(6, "electPort", 30, 15), STM4(7, "electPort", 30, 15), STM8(8,
        "electPort", 30, 15), STM16(9, "electPort", 30, 15), STM32(10, "electPort", 30, 15), STM64(11, "electPort", 30, 15), STM256(12, "electPort", 30, 15), ETH(13, "ethPort", 20, 20), FETH(14,
        "ethPort", 20, 20), GETH(15, NODES.OpticalConnector, 20, 20), TENGETH(16), Serial(17), Aux(18), Controller(19), Supervision(20), SFP(21, "alcatelSlimOptPort", 30, 20), SFPPLUS(22,
        "alcatelSlimOptPort", 30, 20), XFP(23, "alcatelSlimOptPort", 30, 20), IF(24), OpticalConnector(25, "optConn", 20, 20), FortyGETH(26), GBIC(27, "alcatelSlimOptPort", 30, 20), XENPAK(28,
        "alcatelSlimOptPort", 30, 20), X2(29), WDM(30, "optConn", 20, 20), HundredGETH(31), Line(32, "optConn", 20, 20), OTU1(33), OTU2(34), OTU2e(35), OTU3(36), OTU3e2(37), OTU4(38), Lambda(39), Thru(
        40), CLS(41), OMD(42), IOM(43), EXP(44), DCM(45), Lambda_WDM_OSC(46, "optConn", 20, 20), WDM_BAND(47, "optConn", 20, 20), ODU1(48), ODU1e(49), ODU1f(50), ODU2(51), ODU2e(52), ODU2f(53), ODU3(
        54), ODU3e1(55), ODU3e2(56), ODU4(57), ADSL(58), GPON(59), ADSL2PLUS(60), VDSL2(61), POTS(62), ISDN(63), RF(64), ODU0(65), ODUFlex(66), OTU1e(67), OTU3e1(68), FC100(69), FC200(70), FC400(
        71), FC800(72), FC1200(73), TENGELAN(74), TENGEWAN(75), FICON(76), FICONEXPRESS(77), FICON4G(78), FICON8G(79), ESCON(80), HD_SDI(81), DVB_ASI(82), SDI(83), FDDI(84), _3G_SDI(85), ALARM(86), Clock(
        87), DCM_IN(88), DCM_OUT(89), Line_IN(90), Line_OUT(91), Main_Line(92), MON_IN(93), MON_OUT(94), phone(95), Protection_Line(96), TimeSignal(97), VOA(98), WDM_Even_Band(99), WDM_IN(100), WDM_Odd_Band(
        101), WDM_OUT(102), XGPON(103), NGPON(104), _10GPON(105), ONT(106), OLT(107), POS(108, "electPort", 30, 15), CPOS(109, "electPort", 30, 15), EXPI(110), EXPO(111), AM(112), DM(113), xDSL(114), HDSL(115), VDSL(116), RPR(117), COMBO(118),
    GFAST(119), SHDSL(120),UNKNOWN(-1),Channel(121),Channel_In(122),Channel_Out(123),Comm(124),Comm_In(125),Comm_Out(126),Switch(127),Switch_In(128),Switch_Out(129),MPO(130),NNI_OPT(131)



    ;

    private static Map<String, NodeInterfaceType> mapLowerCase = new HashMap<String, NodeInterfaceType>();

    static
    {
        for (NodeInterfaceType atype : values())
        {
            mapLowerCase.put(atype.toString().toLowerCase(), atype);
        }
    }

    private int value;
    private String imgKey;
    private NODES nodeKey;
    private int width;
    private int height;

    NodeInterfaceType(int value) {
        this(value, null);
    }

    NodeInterfaceType(int value, String imgKey) {
        this(value, imgKey, 0, 0);
    }

    NodeInterfaceType(int value, String imgKey, int width, int height) {
        this(value, imgKey, null, width, height);
    }

    NodeInterfaceType(int value, NODES nodeKey, int width, int height) {
        this(value, null, nodeKey, width, height);
    }

    NodeInterfaceType(int value, String imgKey, NODES nodeKey, int width, int height) {
        this.value = value;
        this.imgKey = imgKey;
        this.nodeKey = nodeKey;
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getheight() {
        return height;
    }

    // the valueOfMethod
    public static NodeInterfaceType fromInt(int value) {

        switch (value)
        {
            case 1:
                return E1;
            case 2:
                return E2;
            case 3:
                return E3;
            case 4:
                return E4;
            case 5:
                return STM1;
            case 6:
                return STM2;
            case 7:
                return STM4;
            case 8:
                return STM8;
            case 9:
                return STM16;
            case 10:
                return STM32;
            case 11:
                return STM64;
            case 12:
                return STM256;
            case 13:
                return ETH;
            case 14:
                return FETH;
            case 15:
                return GETH;
            case 16:
                return TENGETH;
            case 17:
                return Serial;
            case 18:
                return Aux;
            case 19:
                return Controller;
            case 20:
                return Supervision;
            case 21:
                return SFP;
            case 22:
                return SFPPLUS;
            case 23:
                return XFP;
            case 24:
                return IF;
            case 25:
                return OpticalConnector;
            case 26:
                return FortyGETH;
            case 27:
                return GBIC;
            case 28:
                return XENPAK;
            case 29:
                return X2;
            case 30:
                return WDM;
            case 31:
                return HundredGETH;
            case 32:
                return Line;
            case 33:
                return OTU1;
            case 34:
                return OTU2;
            case 35:
                return OTU2e;
            case 36:
                return OTU3;
            case 37:
                return OTU3e2;
            case 38:
                return OTU4;
            case 39:
                return Lambda;
            case 40:
                return Thru;
            case 41:
                return CLS;
            case 42:
                return OMD;
            case 43:
                return IOM;
            case 44:
                return EXP;
            case 45:
                return DCM;
            case 46:
                return Lambda_WDM_OSC;
            case 47:
                return WDM_BAND;

            case 48:
                return ODU1;
            case 49:
                return ODU1e;
            case 50:
                return ODU1f;
            case 51:
                return ODU2;
            case 52:
                return ODU2e;
            case 53:
                return ODU2f;
            case 54:
                return ODU3;
            case 55:
                return ODU3e1;
            case 56:
                return ODU3e2;
            case 57:
                return ODU4;
            case 58:
                return ADSL;
            case 59:
                return GPON;
            case 60:
                return ADSL2PLUS;
            case 61:
                return VDSL2;
            case 62:
                return POTS;
            case 63:
                return ISDN;
            case 64:
                return RF;
            case 65:
                return ODU0;
            case 66:
                return ODUFlex;
            case 67:
                return OTU1e;
            case 68:
                return OTU3e1;
            case 69:
                return FC100;
            case 70:
                return FC200;
            case 71:
                return FC400;
            case 72:
                return FC800;
            case 73:
                return FC1200;
            case 74:
                return TENGELAN;
            case 75:
                return TENGEWAN;
            case 76:
                return FICON;
            case 77:
                return FICONEXPRESS;
            case 78:
                return FICON4G;
            case 79:
                return FICON8G;
            case 80:
                return ESCON;
            case 81:
                return HD_SDI;
            case 82:
                return DVB_ASI;
            case 83:
                return SDI;
            case 84:
                return FDDI;
            case 85:
                return _3G_SDI;
            case 86:
                return ALARM;
            case 87:
                return Clock;
            case 88:
                return DCM_IN;
            case 89:
                return DCM_OUT;
            case 90:
                return Line_IN;
            case 91:
                return Line_OUT;
            case 92:
                return Main_Line;
            case 93:
                return MON_IN;
            case 94:
                return MON_OUT;
            case 95:
                return phone;
            case 96:
                return Protection_Line;
            case 97:
                return TimeSignal;
            case 98:
                return VOA;
            case 99:
                return WDM_Even_Band;
            case 100:
                return WDM_IN;
            case 101:
                return WDM_Odd_Band;
            case 102:
                return WDM_OUT;
            case 103:
                return XGPON;
            case 104:
                return NGPON;
            case 105:
                return _10GPON;
            case 106:
                return ONT;
            case 107:
                return OLT;
            case 108:
                return POS;
            case 109:
                return CPOS;
            case 110:
                return EXPI;
            case 111:
                return EXPO;
            case 112:
                return AM;
            case 113:
                return DM;
            case 114:
                return xDSL;
            case 115:
                return HDSL;
            case 116:
                return VDSL;
            case 117:
                return RPR;
            case 118:
                return COMBO;
            case 119:
                return GFAST;
            case 120:
                return SHDSL;
            case 121:
                return Channel;
            case 122:
                return Channel_In;
            case 123:
                return  Channel_Out;
            case 124:
                return  Comm;
            case 125:
                return  Comm_In;
            case 126:
                return  Comm_Out;
            case 127:
                return  Switch;
            case 128:
                return  Switch_In;
            case 129:
                return  Switch_Out;
            case 130:
                return MPO;
            case 131:
                return NNI_OPT;


            default:
                return UNKNOWN;
        }
    }

    public static NodeInterfaceType[] getAtmEthernetInterfaceType() {

        NodeInterfaceType[] ATM_EthList = new NodeInterfaceType[getAtmInterfaceType().length + getEthernetInterfaceType().length];

        for (int i = 0; i < ATM_EthList.length; i++)
        {
            if(i < getAtmInterfaceType().length)
            {
                ATM_EthList[i] = getAtmInterfaceType()[i];
            }
            else
            {
                ATM_EthList[i] = getEthernetInterfaceType()[i - getAtmInterfaceType().length];
            }
        }
        return ATM_EthList;
    }

    public static NodeInterfaceType[] getAtmInterfaceType() {
        NodeInterfaceType[] atmTransmissionMode = new NodeInterfaceType[] { NodeInterfaceType.E1, NodeInterfaceType.E2, NodeInterfaceType.E3, NodeInterfaceType.E4, NodeInterfaceType.STM1,
            NodeInterfaceType.STM2, NodeInterfaceType.STM4, NodeInterfaceType.STM8, NodeInterfaceType.STM16, NodeInterfaceType.STM32, NodeInterfaceType.STM64, NodeInterfaceType.POS,
            NodeInterfaceType.CPOS };
        return atmTransmissionMode;
    }

    public static List<NodeInterfaceType> getADSLInterfaceType() {
        List<NodeInterfaceType> adslTransmissionMode = new ArrayList<NodeInterfaceType>();
        adslTransmissionMode.add(NodeInterfaceType.ADSL);
        adslTransmissionMode.add(NodeInterfaceType.ADSL2PLUS);
        adslTransmissionMode.add(NodeInterfaceType.SHDSL);
        return adslTransmissionMode;
    }

    public static NodeInterfaceType[] getEthernetInterfaceType() {
        NodeInterfaceType[] ethTransmissionMode = new NodeInterfaceType[] { NodeInterfaceType.FETH, NodeInterfaceType.GETH, NodeInterfaceType.ETH, NodeInterfaceType.FortyGETH,
            NodeInterfaceType.HundredGETH, NodeInterfaceType.TENGETH };
        return ethTransmissionMode;
    }

    /**
     * @return list of values replacing UNKNOWN by null
     */
    public static NodeInterfaceType[] getValues() {
        NodeInterfaceType[] values = new NodeInterfaceType[] { null, NodeInterfaceType.E1, NodeInterfaceType.E2, NodeInterfaceType.E3, NodeInterfaceType.E4, NodeInterfaceType.STM1,
            NodeInterfaceType.STM2, NodeInterfaceType.STM4, NodeInterfaceType.STM8, NodeInterfaceType.STM16, NodeInterfaceType.STM32, NodeInterfaceType.STM64, NodeInterfaceType.STM256,
            NodeInterfaceType.ETH, NodeInterfaceType.FETH, NodeInterfaceType.GETH, NodeInterfaceType.TENGETH, NodeInterfaceType.Serial, NodeInterfaceType.Aux, NodeInterfaceType.Controller,
            NodeInterfaceType.Supervision, NodeInterfaceType.SFP, NodeInterfaceType.SFPPLUS, NodeInterfaceType.XFP, NodeInterfaceType.IF, NodeInterfaceType.OpticalConnector,
            NodeInterfaceType.HundredGETH, NodeInterfaceType.FortyGETH, NodeInterfaceType.GBIC, NodeInterfaceType.XENPAK, NodeInterfaceType.X2, NodeInterfaceType.WDM, NodeInterfaceType.Line,
            NodeInterfaceType.OTU1, NodeInterfaceType.OTU2, NodeInterfaceType.OTU2e, NodeInterfaceType.OTU3, NodeInterfaceType.OTU3e2, NodeInterfaceType.OTU4, NodeInterfaceType.IOM,
            NodeInterfaceType.EXP, NodeInterfaceType.DCM, NodeInterfaceType.Lambda_WDM_OSC, NodeInterfaceType.WDM_BAND, NodeInterfaceType.ODU1, NodeInterfaceType.ODU1e, NodeInterfaceType.ODU1f,
            NodeInterfaceType.ODU2, NodeInterfaceType.ODU2e, NodeInterfaceType.ODU2f, NodeInterfaceType.ODU3, NodeInterfaceType.ODU3e1, NodeInterfaceType.ODU3e2, NodeInterfaceType.ODU4,
            NodeInterfaceType.ADSL, NodeInterfaceType.SHDSL, NodeInterfaceType.GPON, NodeInterfaceType.ADSL2PLUS, NodeInterfaceType.VDSL2, NodeInterfaceType.POTS, NodeInterfaceType.ISDN, NodeInterfaceType.RF,
            NodeInterfaceType.ODU0, NodeInterfaceType.ODUFlex, NodeInterfaceType.OTU1e, NodeInterfaceType.OTU3e1, NodeInterfaceType.FC100, NodeInterfaceType.FC200, NodeInterfaceType.FC400,
            NodeInterfaceType.FC800, NodeInterfaceType.FC1200, NodeInterfaceType.TENGELAN, NodeInterfaceType.TENGEWAN, NodeInterfaceType.FICON, NodeInterfaceType.FICONEXPRESS,
            NodeInterfaceType.FICON4G, NodeInterfaceType.FICON8G, NodeInterfaceType.ESCON, NodeInterfaceType.HD_SDI, NodeInterfaceType.DVB_ASI, NodeInterfaceType.SDI, NodeInterfaceType.FDDI,
            NodeInterfaceType._3G_SDI, NodeInterfaceType.ALARM, NodeInterfaceType.Clock, NodeInterfaceType.DCM_IN, NodeInterfaceType.DCM_OUT, NodeInterfaceType.Line_IN,
            NodeInterfaceType.Line_OUT, NodeInterfaceType.Main_Line, NodeInterfaceType.MON_IN, NodeInterfaceType.MON_OUT, NodeInterfaceType.phone, NodeInterfaceType.Protection_Line,
            NodeInterfaceType.TimeSignal, NodeInterfaceType.VOA, NodeInterfaceType.WDM_Even_Band, NodeInterfaceType.WDM_IN, NodeInterfaceType.WDM_Odd_Band, NodeInterfaceType.WDM_OUT,
            NodeInterfaceType.Thru, NodeInterfaceType.Lambda, NodeInterfaceType.XGPON, NodeInterfaceType.NGPON, NodeInterfaceType._10GPON, NodeInterfaceType.ONT, NodeInterfaceType.OLT,
            NodeInterfaceType.POS, NodeInterfaceType.CPOS, NodeInterfaceType.EXPI, NodeInterfaceType.EXPO, NodeInterfaceType.AM, NodeInterfaceType.DM, NodeInterfaceType.xDSL, NodeInterfaceType.HDSL, NodeInterfaceType.VDSL, NodeInterfaceType.RPR, NodeInterfaceType.COMBO,NodeInterfaceType.GFAST,
            NodeInterfaceType.Channel,
            NodeInterfaceType.Channel_In,
            NodeInterfaceType.Channel_Out,
            NodeInterfaceType.Comm,
            NodeInterfaceType.Comm_In,
            NodeInterfaceType.Comm_Out,
            NodeInterfaceType.Switch,
            NodeInterfaceType.Switch_In,
            NodeInterfaceType.Switch_Out,
            NodeInterfaceType.MPO,
            NodeInterfaceType.NNI_OPT};
        return values;
    }

    public static NodeInterfaceType valueOfNodeInterface(String type) {
        if(type == null)
            return null;

        if(type.compareToIgnoreCase(TransmissionMode.ETHERNET.toString()) == 0)
            return NodeInterfaceType.ETH;
        if(type.compareToIgnoreCase(TransmissionMode.ETHERNET_E1.toString()) == 0)
            return NodeInterfaceType.ETH;

        if(type.equalsIgnoreCase("TenGig"))
        {
            return NodeInterfaceType.TENGETH;
        }
        if(type.equalsIgnoreCase("FICON EXPRESS"))
        {
            return NodeInterfaceType.FICONEXPRESS;
        }
        if(type.equalsIgnoreCase("Gig"))
        {
            return NodeInterfaceType.GETH;
        }
        if(type.equalsIgnoreCase("FastEth"))
        {
            return NodeInterfaceType.FETH;
        }
        if(type.equalsIgnoreCase("Eth"))
        {
            return NodeInterfaceType.ETH;
        }
        if(type.equalsIgnoreCase("_10GPON") || type.equalsIgnoreCase("10GPON"))
        {
            return NodeInterfaceType._10GPON;
        }
        if(type.equalsIgnoreCase("FortyGigE") )
        {
            return NodeInterfaceType.FortyGETH;
        }
        if(type.equalsIgnoreCase("HundredGigE"))
        {
            return NodeInterfaceType.TENGETH;
        }

        String typeLowerCase = type.toLowerCase();

        return mapLowerCase.get(typeLowerCase);

        // for (NodeInterfaceType atype : NodeInterfaceType.values())
        // {
        // if(type.compareToIgnoreCase(atype.toString()) == 0)
        // {
        // return atype;
        // }
        // }
        //
        //
        // return null;
    }

    public Double getDownCapacity() {
        switch (this)
        {
            case GPON:
                return 2.5 * 1024;
            case _10GPON:
            case XGPON:
                return (double) (10 * 1024);
            default:
                break;
        }
        return null;
    }

    public Double getCapacity() {

        switch (this)
        {
            case E1:
                return 2.0;
            case E2:
                return 8.0;
            case E3:
                return 34.0;
            case E4:
                return 140.0;
            case STM1:
                return 155.520;
            case STM2:
                return 311.04;
            case STM4:
                return 622.08;
            case STM8:
                return 1244.160;
            case STM16:
                return 2488.320;
            case STM32:
                return 4976.64;
            case STM64:
                return 9953.280;
            case STM256:
                return 39813.120;
            case ETH:
                return 10.0;
            case FETH:
                return 100.0;
            case GETH:
                return 1000.0;
            case TENGETH:
                return 10000.0;
            case Serial:
                return null;
            case Aux:
                return null;
            case Controller:
                return null;
            case Supervision:
                return null;
            case SFP:
                return null;
            case SFPPLUS:
                return null;
            case XFP:
                return null;
            case IF:
                return null;
            case OpticalConnector:
                return null;
            case FortyGETH:
                return 40000.0;
            case HundredGETH:
                return 100000.0;
            case GBIC:
                return null;
            case X2:
                return null;
            case WDM:
                return 0.0;
            case Line:
                return 0.0;
            case OTU1:
                return 2723.84;
            case OTU2:
                return 10037.273924;
            case OTU2e:
                return 11356.16;
            case OTU3:
                return 44042.24;
            case OTU3e2:
                return 45649.92;
            case OTU4:
                return 114688.0;
            case Lambda_WDM_OSC:
                return 0.0;
            case Lambda:
                return 0.0;
            case WDM_BAND:
                return 0.0;
            case ODU0:
                return 1244.16;
            case ODU1:
                return 2498.775126;
            case ODU1e:
                return 10355.829832;
            case ODU1f:
                return 10562.946429;
            case ODU2:
                return 10037.273924;
            case ODU2e:
                return 10399.525316;
            case ODU2f:
                return 10607.515823;
            case ODU3:
                return 40319.218983;
            case ODU3e1:
                return 41774.364407;
            case ODU3e2:
                return 43849.473180;
            case ODU4:
                return 104794.446000;
            case ODUFlex:
                return 104794.446000;
            case OTU1e:
                return 11049.107;
            case OTU3e1:
                return 44570.975;
            case FC100:
                return 1062.5;
            case FC200:
                return 2125.0;
            case FC400:
                return 4250.0;
            case FC800:
                return 8500.0;
            case FC1200:
                return 10520.0;
            case TENGELAN:
                return 10312.0;
            case TENGEWAN:
                return 9953.0;
            case FICON:
                return 1062.5;
            case FICONEXPRESS:
                return 2125.0;
            case FICON4G:
                return 4250.0;
            case FICON8G:
                return 8500.0;
            case ESCON:
                return 200.0;
            case HD_SDI:
                return 1485.0;
            case DVB_ASI:
                return 270.0;
            case SDI:
                return 270.0;
            case FDDI:
                return 125.0;
            case _3G_SDI:
                return 2970.0;
            case GPON:
                return 1.25 * 1024;
            case _10GPON:
                return 2.5 * 1024;
            case POS:
                return 155.520;
            case CPOS:
                return 155.520;
            case EXP:
                return 0.0;
            case EXPI:
                return 0.0;
            case EXPO:
                return 0.0;
            case AM:
                return 0.0;
            case DM:
                return 0.0;
            case xDSL:
                return 6.0;
            case HDSL:
                return 8.0;
            case VDSL:
                return 55.0;
            case ADSL:
            case SHDSL:
                return 2.0;
            case POTS:
                return 2.0;
            case OLT:
                return 2.0;
            case ONT:
                return 2.0;
            case GFAST:
                return 55.0;
            default:
                break;
        }
        return null;
    }

    public NodeInterfaceType getLowestType(NodeInterfaceType secondType) {

        if(this != null && this.equals(secondType))
            return this;

        Double firstCap = this.getCapacity();
        Double secondCap = secondType.getCapacity();

        if(null == firstCap && null == secondCap)
            return null;
        if(null == firstCap)
            return secondType;
        if(null == secondCap)
            return this;

        if(firstCap < secondCap)
            return this;

        return secondType;
    }

    public String getRouterPortTypeToDisplay() {

        if(this.equals(NodeInterfaceType.TENGETH))
        {
            return "TenGig";
        }
        if(this.equals(NodeInterfaceType.GETH))
        {
            return "Gig";
        }
        if(this.equals(NodeInterfaceType.FETH))
        {
            return "FastEth";
        }
        if(this.equals(NodeInterfaceType.ETH))
        {
            return "Eth";
        }
        return this.toString();
    }

    public boolean isCompatible(NodeInterfaceType interface2, boolean isStmSamePort) {

        if(interface2 != null)
        {
            if(this.getPortType() == PortType.Line || this.getPortType() == PortType.Line_In || this.getPortType() == PortType.Line_Out || interface2.getPortType() == PortType.Line
               || interface2.getPortType() == PortType.Line_In || interface2.getPortType() == PortType.Line_Out)
                return true;
            if(this == RF || interface2 == NodeInterfaceType.RF)
                return false;
            if(isFC() && !interface2.isFC())
                return false;
            if(!isFC() && interface2.isFC())
                return false;
            if(this.getPortType() == PortType.WDM || this.getPortType() == PortType.WDM_In || this.getPortType() == PortType.WDM_Out || interface2.getPortType() == PortType.WDM
               || interface2.getPortType() == PortType.WDM_In || interface2.getPortType() == PortType.WDM_Out)
                return true;
            else if(isE1() && interface2.isE1())
                return true;
            else if(isFC() && interface2.isFC())
            {
                if(getCapacity() != null && interface2.getCapacity() != null)
                    if(getCapacity().doubleValue() == interface2.getCapacity().doubleValue())
                        return true;
                return false;
            }
            else if(isEthernetElectrical() && interface2.isEthernetElectrical())
                return true;
            else if(isEthernetOptical() && interface2.isEthernetOptical())
                return true;
            else if(isXDSL() && interface2.isXDSL())
                return true;
            else if(isStmCompatible(interface2, isStmSamePort))
                return true;
            if((isStmType() && interface2 == NodeInterfaceType.OpticalConnector) || (interface2.isStmType() && this == NodeInterfaceType.OpticalConnector))
                return true;
            else if(this == interface2)
                return true;
        }

        return false;
    }

    public boolean isFC() {
        if(this == FC100 || this == FC200 || this == FC400 || this == FC800 || this == FC1200)
            return true;
        else
            return false;
    }

    public boolean isGPON() {
        if(this == GPON || this == XGPON || this == NGPON)
            return true;
        else
            return false;
    }

    public boolean isE1() {

        if(this == E1)
            return true;

        return false;
    }

    public boolean isElectrical() {

        if(isTdmInterface() || this == STM1 || this == STM2 || this == STM4 || this == ETH || this == FETH || this == GETH || this == TENGETH || this == Serial || this == Aux || this == Controller
           || this == Supervision || this == IF || isFC() || isXDSL() || this == TENGELAN || this == TENGEWAN || this == DVB_ASI || this == SDI || this == POS || this == CPOS)
            return true;

        return false;
    }

    public boolean isEthernet() {

        if(isEthernetElectrical() || isEthernetOptical())
            return true;

        return false;
    }

    public boolean isEth(){
        if(this == ETH ||this == FETH || this == GETH || this == TENGETH || this == FortyGETH || this == HundredGETH )
            return true;
        else
            return false;
    }
    public boolean isEthernetElectrical() {

        if(this == ETH || this == FETH || this == GETH || isFC() || this == POTS || isXDSL())
            return true;

        return false;
    }

    public boolean isEthernetOptical() {

        if(this == FETH || this == GETH || this == TENGETH || this == FortyGETH || this == HundredGETH || this == TENGELAN || this == TENGEWAN || isFC() || this == ONT || this == OLT || this == GPON
           || this == NGPON || this == XGPON || this == _10GPON  || this == RPR)
            return true;

        return false;
    }

    public boolean isOTU() {
        if(this == OTU1 || this == OTU1e || this == OTU2 || this == OTU2e || this == OTU3 || this == OTU3e1 || this == OTU3e2 || this == OTU4)
            return true;

        return false;
    }

    public boolean isODU() {

        return(this == ODU0 || this == ODU1 || this == ODU1e || this == ODU1f || this == ODU2 || this == ODU2e || this == ODU2f || this == ODU3 || this == ODU3e1 || this == ODU3e2 || this == ODU4 || this == ODUFlex);
    }

    public boolean isModem() {

        if(this == IF)
            return true;

        return false;
    }

    public boolean isOptical() {

        if(this == STM1 || this == STM2 || this == STM4 || this == STM8 || this == STM16 || this == STM32 || this == STM64 || this == STM256 || this == FETH || this == GETH || this == TENGETH
           || this == SFP || this == SFPPLUS || this == XFP || this == FortyGETH || this == HundredGETH || this == OpticalConnector || this == GBIC || this == XENPAK || this == X2 || this == WDM
           || this == TENGELAN || this == TENGEWAN || isFC() || this == FICON || this == FICONEXPRESS || this == FICON4G || this == FICON8G || this == ESCON || this == HD_SDI || this == DVB_ASI
           || this == SDI || this == FDDI || this == _3G_SDI || this == ODU0 || this == ODU1 || this == ODU2 || this == ODU2e || this == ODU3 || this == ODU3e2 || this == ODU4 || this == Line
           || this == OLT || this == ONT || this == GPON || this == XGPON || this == NGPON || this == _10GPON || this == POS || this == CPOS || this == RPR)
            return true;
        return false;
    }

    public boolean isXDSL() {
        return(this == xDSL || this == HDSL || this == VDSL || this == ADSL || this == SHDSL || this == ADSL2PLUS || this == VDSL2 || this == NodeInterfaceType.GFAST);
    }

    public boolean isStmCompatible(NodeInterfaceType interface2, boolean isStmSamePort) {

        if(interface2 != null)
        {
            if(isStmSamePort)
                return(this == interface2);
            else
            {
                if((this == STM1 || this == STM4 || this == STM16 || this == POS || this == CPOS)
                   && (interface2 == STM1 || interface2 == STM4 || interface2 == STM16 || interface2 == POS || interface2 == CPOS))
                    return true;
                else if((this == STM16 || this == RPR) && (interface2 == STM16 || interface2 == RPR))
                    return true;
                else if((this == STM4 || this == STM16 || this == STM64) && (interface2 == STM4 || interface2 == STM16 || interface2 == STM64))
                    return true;
                else if((this == STM64 || this == STM256) && (interface2 == STM64 || interface2 == STM256))
                    return true;
            }
        }

        return false;
    }

    public boolean isStmType() {

        if(this == STM1 || this == STM2 || this == STM4 || this == STM8 || this == STM16 || this == STM32 || this == STM64 || this == STM256 || this == POS || this == CPOS || this == RPR)
            return true;
        return false;
    }

    public boolean isTdmInterface() {

        if(this == E1 || this == E2 || this == E3 || this == E4)
            return true;

        return false;
    }

    public boolean isThru() {

        return this == Thru;
    }

    public boolean isTranceiver() {

        if(this == SFP || this == XFP || this == SFPPLUS || this == GBIC || this == XENPAK || this == X2)
            return true;
        else
            return false;
    }

    // the identifierMethod
    public int toInt() {
        return value;
    }

    public String toString() {

        switch (this)
        {
            case E1:
                return "E1";
            case E2:
                return "E2";
            case E3:
                return "E3";
            case E4:
                return "E4";
            case STM1:
                return "STM1";
            case STM2:
                return "STM2";
            case STM4:
                return "STM4";
            case STM8:
                return "STM8";
            case STM16:
                return "STM16";
            case STM32:
                return "STM32";
            case STM64:
                return "STM64";
            case STM256:
                return "STM256";
            case ETH:
                return "ETH";
            case FETH:
                return "FETH";
            case GETH:
                return "GETH";
            case TENGETH:
                return "TENGETH";
            case Serial:
                return "Serial";
            case Aux:
                return "Aux";
            case Controller:
                return "Controller";
            case Supervision:
                return "Supervision";
            case SFP:
                return "SFP";
            case SFPPLUS:
                return "SFPPLUS";
            case XFP:
                return "XFP";
            case IF:
                return "IF";
            case OpticalConnector:
                return "OpticalConnector";
            case FortyGETH:
                return "FortyGETH";
            case HundredGETH:
                return "HundredGETH";
            case GBIC:
                return "GBIC";
            case XENPAK:
                return "XENPAK";
            case X2:
                return "X2";
            case WDM:
                return "WDM";
            case Line:
                return "Line";
            case OTU1:
                return "OTU1";
            case OTU1e:
                return "OTU1e";
            case OTU2:
                return "OTU2";
            case OTU2e:
                return "OTU2e";
            case OTU3:
                return "OTU3";
            case OTU3e1:
                return "OTU3e1";
            case OTU3e2:
                return "OTU3e2";
            case OTU4:
                return "OTU4";
            case Lambda:
                return "Lambda";
            case Thru:
                return "Thru";
            case CLS:
                return "CLS";
            case OMD:
                return "OMD";
            case IOM:
                return "IOM";
            case EXP:
                return "EXP";
            case DCM:
                return "DCM";
            case Lambda_WDM_OSC:
                return "Lambda_WDM_OSC";
            case WDM_BAND:
                return "WDM_BAND";
            case ODU0:
                return "ODU0";
            case ODU1:
                return "ODU1";
            case ODU1e:
                return "ODU1e";
            case ODU1f:
                return "ODU1f";
            case ODU2:
                return "ODU2";
            case ODU2e:
                return "ODU2e";
            case ODU2f:
                return "ODU2f";
            case ODU3:
                return "ODU3";
            case ODU3e1:
                return "ODU3e1";
            case ODU3e2:
                return "ODU3e2";
            case ODU4:
                return "ODU4";
            case ODUFlex:
                return "ODUFlex";
            case ADSL:
                return "ADSL";
            case SHDSL:
                return "SHDSL";
            case GPON:
                return "GPON";
            case ADSL2PLUS:
                return "ADSL2PLUS";
            case VDSL2:
                return "VDSL2";
            case POTS:
                return "POTS";
            case ISDN:
                return "ISDN";
            case RF:
                return "RF";
            case FC100:
                return "FC100";
            case FC200:
                return "FC200";
            case FC400:
                return "FC400";
            case FC800:
                return "FC800";
            case FC1200:
                return "FC1200";
            case TENGELAN:
                return "TENGELAN";
            case TENGEWAN:
                return "TENGEWAN";
            case FICON:
                return "FICON";
            case FICONEXPRESS:
                return "FICONEXPRESS";
            case FICON4G:
                return "FICON4G";
            case FICON8G:
                return "FICON8G";
            case ESCON:
                return "ESCON";
            case HD_SDI:
                return "HD-SDI";
            case DVB_ASI:
                return "DVB-ASI";
            case SDI:
                return "SDI";
            case FDDI:
                return "FDDI";
            case _3G_SDI:
                return "3G-SDI";
            case ALARM:
                return "ALARM";
            case Clock:
                return "Clock";
            case DCM_IN:
                return "DCM_IN";
            case DCM_OUT:
                return "DCM_OUT";
            case Line_IN:
                return "Line_IN";
            case Line_OUT:
                return "Line_OUT";
            case Main_Line:
                return "Main_Line";
            case MON_IN:
                return "MON_IN";
            case MON_OUT:
                return "MON_OUT";
            case phone:
                return "phone";
            case Protection_Line:
                return "Protection_Line";
            case TimeSignal:
                return "Time Signal";
            case VOA:
                return "VOA";
            case WDM_Even_Band:
                return "WDM_Even_Band";
            case WDM_IN:
                return "WDM_IN";
            case WDM_Odd_Band:
                return "WDM_Odd_Band";
            case WDM_OUT:
                return "WDM_OUT";
            case XGPON:
                return "XGPON";
            case NGPON:
                return "NGPON";
            case _10GPON:
                return "10GPON";
            case ONT:
                return "ONT";
            case OLT:
                return "OLT";
            case POS:
                return "POS";
            case CPOS:
                return "CPOS";
            case EXPI:
                return "EXPI";
            case EXPO:
                return "EXPO";
            case AM:
                return "AM";
            case DM:
                return "DM";
            case xDSL:
                return "xDSL";
            case HDSL:
                return "HDSL";
            case VDSL:
                return "VDSL";
            case RPR:
                return "RPR";
            case COMBO:
                return "COMBO";
            case GFAST:
                return "GFAST";
            case Channel:
                return "Channel";
            case Channel_In:
                return "Channel_In";
            case Channel_Out:
                return "Channel_Out";
            case Comm:
                return "Comm";
            case Comm_In:
                return "Comm_In";
            case Comm_Out:
                return "Comm_Out";
            case Switch:
                return "Switch";
            case Switch_In:
                return "Switch_In";
            case Switch_Out:
                return "Switch_Out";
            case MPO:
                return "MPO";
            case NNI_OPT:
                return "NNI_OPT";
            default:
                break;
        }
        return "UNKNOWN";
    }

    /**
     * get Stm Capacity
     *
     * @return int Stm Capacity
     */
    public int getStm1Capacity() {

        switch (this)
        {
            case STM1:
            case POS:
            case CPOS:
                return 1;
            case STM2:
                return 2;
            case STM4:
                return 4;
            case STM8:
                return 8;
            case RPR:
            case STM16:
                return 16;
            case STM32:
                return 32;
            case STM64:
                return 64;
            case STM256:
                return 256;

            default:
                return -1;
        }
    }

    public static boolean validateMDFPort(NodeInterfaceType nodeInterfaceType, Set<NodeInterfaceType> technologies) {
        List<NodeInterfaceType> acceptableNodeInterfaceTypeList = new ArrayList<NodeInterfaceType>();
        acceptableNodeInterfaceTypeList.add(POTS);
        acceptableNodeInterfaceTypeList.add(VDSL2);
        acceptableNodeInterfaceTypeList.add(ADSL);
        acceptableNodeInterfaceTypeList.add(ADSL2PLUS);
        acceptableNodeInterfaceTypeList.add(GETH);
        acceptableNodeInterfaceTypeList.add(FETH);
        acceptableNodeInterfaceTypeList.add(ETH);
        acceptableNodeInterfaceTypeList.add(xDSL);
        acceptableNodeInterfaceTypeList.add(VDSL);
        acceptableNodeInterfaceTypeList.add(HDSL);
        acceptableNodeInterfaceTypeList.add(SHDSL);
        acceptableNodeInterfaceTypeList.add(GFAST);

        if(acceptableNodeInterfaceTypeList.contains(nodeInterfaceType))
        {
            return true;
        }

        for(NodeInterfaceType technology : technologies)
        {
            if(acceptableNodeInterfaceTypeList.contains(technology))
            {
                return true;
            }
        }

        return false;
    }

    public static boolean validateODfPort(NodeInterfaceType nodeInterfaceType, Set<NodeInterfaceType> technologies) {
        List<NodeInterfaceType> acceptableNodeInterfaceTypeList = new ArrayList<NodeInterfaceType>();
        acceptableNodeInterfaceTypeList.add(GPON);
        acceptableNodeInterfaceTypeList.add(XGPON);
        acceptableNodeInterfaceTypeList.add(NGPON);
        acceptableNodeInterfaceTypeList.add(_10GPON);
        acceptableNodeInterfaceTypeList.add(ONT);
        acceptableNodeInterfaceTypeList.add(OLT);

        if(validateFOPort(nodeInterfaceType))
            return true;

        if(acceptableNodeInterfaceTypeList.contains(nodeInterfaceType))
        {
            return true;
        }

        for(NodeInterfaceType technology : technologies)
        {
            if(acceptableNodeInterfaceTypeList.contains(technology))
            {
                return true;
            }
        }

        return false;
    }

    public static boolean validateFOPort(NodeInterfaceType nodeInterfaceType) {
        if(nodeInterfaceType.equals(WDM))
            return true;
        if(nodeInterfaceType.equals(STM1))
            return true;
        if(nodeInterfaceType.equals(GETH))
            return true;
        if(nodeInterfaceType.equals(CPOS))
            return true;
        if(nodeInterfaceType.equals(STM2))
            return true;
        if(nodeInterfaceType.equals(STM4))
            return true;
        if(nodeInterfaceType.equals(STM8))
            return true;
        if(nodeInterfaceType.equals(STM16))
            return true;
        if(nodeInterfaceType.equals(STM32))
            return true;
        if(nodeInterfaceType.equals(STM64))
            return true;
        if(nodeInterfaceType.equals(STM256))
            return true;
        if(nodeInterfaceType.equals(FC100))
            return true;
        if(nodeInterfaceType.equals(FC200))
            return true;
        if(nodeInterfaceType.equals(FC400))
            return true;
        if(nodeInterfaceType.equals(FC800))
            return true;
        if(nodeInterfaceType.equals(FC1200))
            return true;
        if(nodeInterfaceType.equals(FICON))
            return true;
        if(nodeInterfaceType.equals(FICON4G))
            return true;
        if(nodeInterfaceType.equals(FICON8G))
            return true;
        if(nodeInterfaceType.equals(FICONEXPRESS))
            return true;
        if(nodeInterfaceType.equals(ESCON))
            return true;
        if(nodeInterfaceType.equals(FDDI))
            return true;
        if(nodeInterfaceType.equals(_3G_SDI))
            return true;
        if(nodeInterfaceType.equals(HD_SDI))
            return true;
        if(nodeInterfaceType.equals(ODU0))
            return true;
        if(nodeInterfaceType.equals(ODU1))
            return true;
        if(nodeInterfaceType.equals(ODU2))
            return true;
        if(nodeInterfaceType.equals(ODU1e))
            return true;
        if(nodeInterfaceType.equals(ODU1f))
            return true;
        if(nodeInterfaceType.equals(ODU2e))
            return true;
        if(nodeInterfaceType.equals(ODU2f))
            return true;
        if(nodeInterfaceType.equals(ODU3))
            return true;
        if(nodeInterfaceType.equals(ODU3e1))
            return true;
        if(nodeInterfaceType.equals(ODU3e2))
            return true;
        if(nodeInterfaceType.equals(ODU4))
            return true;
        if(nodeInterfaceType.equals(ODUFlex))
            return true;
        if(nodeInterfaceType.equals(GPON))
            return true;
        if(nodeInterfaceType.equals(ONT))
            return true;
        if(nodeInterfaceType.equals(OLT))
            return true;
        if(nodeInterfaceType.isXDSL())
            return true;
        if(nodeInterfaceType.isGPON())
            return true;
        return false;
    }

    public PortType getPortType() {
        switch (this)
        {
            case E1:
                return PortType.Tdm;
            case E2:
                return PortType.Tdm;
            case E3:
                return PortType.Tdm;
            case E4:
                return PortType.Tdm;
            case STM1:
                return PortType.Client;
            case STM2:
                return PortType.Client;
            case STM4:
                return PortType.Client;
            case STM8:
                return PortType.Client;
            case STM16:
                return PortType.Client;
            case STM32:
                return PortType.Client;
            case STM64:
                return PortType.Client;
            case STM256:
                return PortType.Client;
            case ETH:
                return PortType.Client;
            case FETH:
                return PortType.Client;
            case GETH:
                return PortType.Client;
            case TENGETH:
                return PortType.Client;
            case Serial:
                return PortType.Unkown;
            case Aux:
                return PortType.Unkown;
            case Controller:
                return PortType.Unkown;
            case Supervision:
                return PortType.Supervision;
            case SFP:
                return PortType.Unkown;
            case SFPPLUS:
                return PortType.Unkown;
            case XFP:
                return PortType.Unkown;
            case IF:
                return PortType.Unkown;
            case OpticalConnector:
                return PortType.Unkown;
            case HundredGETH:
                return PortType.Client;
            case FortyGETH:
                return PortType.Client;
            case GBIC:
                return PortType.Unkown;
            case XENPAK:
                return PortType.Unkown;
            case X2:
                return PortType.Unkown;
            case WDM:
                return PortType.WDM;
            case Line:
                return PortType.Line;
            case OTU1:
                return PortType.Line;
            case OTU2:
                return PortType.Line;
            case OTU2e:
                return PortType.Line;
            case OTU3:
                return PortType.Line;
            case OTU3e2:
                return PortType.Line;
            case OTU4:
                return PortType.Line;
            case IOM:
                return PortType.Unkown;
            case EXP:
                return PortType.Exp;
            case DCM:
                return PortType.DCM;
            case Lambda_WDM_OSC:
                return PortType.Lambda;
            case Lambda:
                return PortType.Lambda;
            case WDM_BAND:
                return PortType.WDM;
            case Thru:
                return PortType.Thru;
            case ODU1:
                return PortType.Client;
            case ODU1e:
                return PortType.Client;
            case ODU1f:
                return PortType.Client;
            case ODU2:
                return PortType.Client;
            case ODU2e:
                return PortType.Client;
            case ODU2f:
                return PortType.Client;
            case ODU3:
                return PortType.Client;
            case ODU3e1:
                return PortType.Client;
            case ODU3e2:
                return PortType.Client;
            case ODU4:
                return PortType.Client;
            case ADSL:
                return PortType.copper_Mdf;
            case SHDSL:
                return PortType.copper_Mdf;
            case GFAST:
                return PortType.copper_Mdf;
            case GPON:
                return PortType.copper_Mdf;
            case ADSL2PLUS:
                return PortType.copper_Mdf;
            case VDSL2:
                return PortType.copper_Mdf;
            case POTS:
                return PortType.copper_Mdf;
            case ISDN:
                return PortType.copper_Mdf;
            case xDSL:
                return PortType.copper_Mdf;
            case HDSL:
                return PortType.copper_Mdf;
            case VDSL:
                return PortType.copper_Mdf;
            case RF:
                return PortType.Unkown;
            case ODU0:
                return PortType.Client;
            case ODUFlex:
                return PortType.Client;
            case OTU1e:
                return PortType.Line;
            case OTU3e1:
                return PortType.Line;
            case FC100:
                return PortType.Client;
            case FC200:
                return PortType.Client;
            case FC400:
                return PortType.Client;
            case FC800:
                return PortType.Client;
            case FC1200:
                return PortType.Client;
            case TENGELAN:
                return PortType.Client;
            case TENGEWAN:
                return PortType.Client;
            case FICON:
                return PortType.Client;
            case FICONEXPRESS:
                return PortType.Client;
            case FICON4G:
                return PortType.Client;
            case FICON8G:
                return PortType.Client;
            case ESCON:
                return PortType.Client;
            case HD_SDI:
                return PortType.Unkown;
            case DVB_ASI:
                return PortType.Client;
            case SDI:
                return PortType.Unkown;
            case FDDI:
                return PortType.Unkown;
            case _3G_SDI:
                return PortType.Unkown;
            case ALARM:
                return PortType.Unkown;
            case Clock:
                return PortType.Unkown;
            case DCM_IN:
                return PortType.DCM;
            case DCM_OUT:
                return PortType.DCM;
            case Line_IN:
                return PortType.Line_In;
            case Line_OUT:
                return PortType.Line_Out;
            case Main_Line:
                return PortType.Main_Line;
            case MON_IN:
                return PortType.MON;
            case MON_OUT:
                return PortType.MON;
            case phone:
                return PortType.Unkown;
            case Protection_Line:
                return PortType.Protection_Line;
            case TimeSignal:
                return PortType.Unkown;
            case VOA:
                return PortType.VOA;
            case WDM_Even_Band:
                return PortType.WDM;
            case WDM_IN:
                return PortType.WDM_In;
            case WDM_Odd_Band:
                return PortType.WDM;
            case WDM_OUT:
                return PortType.WDM_Out;
            case CLS:
                return PortType.CLS;
            case OMD:
                return PortType.OMD;
            case POS:
                return PortType.Client;
            case CPOS:
                return PortType.Client;
            case EXPI:
                return PortType.Exp;
            case EXPO:
                return PortType.Exp;
            case AM:
                return PortType.Lambda;
            case DM:
                return PortType.Lambda;
            case Channel:
            case Channel_In:
            case Channel_Out:
                return PortType.Line;
            default:
                return PortType.Unkown;
        }
    }

    public enum PortType {
        Client, Line, WDM, Thru, Exp, Lambda, Main_Line, Tdm, MON, Protection_Line, DCM, copper_Mdf, Unkown, CLS, OMD, Supervision, Line_In, Line_Out, VOA, WDM_In, WDM_Out;
        public static List<PortType> getPortTypeValues() {
            List<PortType> ports = new ArrayList<PortType>();
            for (PortType portType : PortType.values())
            {
                if(!portType.equals(Client))
                {
                    ports.add(portType);
                }
            }
            return ports;
        }
    }

    public boolean carryLambda() {

        if(getPortType().equals(PortType.Lambda))
            return true;
        return false;
    }

    public static List<NodeInterfaceType> getFrequencyTypes()
    {
        List<NodeInterfaceType> types = new ArrayList<NodeInterfaceType>();
        types.add(Lambda);
        types.add(CLS);
        types.add(AM);
        types.add(DM);
        return types;
    }

    public static List<NodeInterfaceType> getLambdaAndClsPortTypes()
    {
        List<NodeInterfaceType> types = new ArrayList<>();
        for (NodeInterfaceType type : values())
        {
            if(type.getPortType() == PortType.Lambda || type.getPortType() == PortType.CLS)
            {
                types.add(type);
            }
        }
        return types;
    }

    public static List<NodeInterfaceType> getLinePortTypes()
    {
        List<NodeInterfaceType> types = new ArrayList<>();
        types.add(Line);
        for (NodeInterfaceType type : values())
        {
            if(type.isOTU())
            {
                types.add(type);
            }
        }
        return types;
    }

    public static NodeInterfaceType fromString(String nodeInterfaceType) {

        switch (nodeInterfaceType) {
            case "E1":
                return E1;
            case "E2":
                return E2;
            case "E3":
                return E3;
            case "E4":
                return E4;
            case "STM1":
                return STM1;
            case "STM2":
                return STM2;
            case "STM4":
                return STM4;
            case "STM8":
                return STM8;
            case "STM16":
                return STM16;
            case "STM32":
                return STM32;
            case "STM64":
                return STM64;
            case "STM256":
                return STM256;
            case "ETH":
                return ETH;
            case "FETH":
                return FETH;
            case "GETH":
                return GETH;
            case "TENGETH":
                return TENGETH;
            case "Serial":
                return Serial;
            case "Aux":
                return Aux;
            case "Controller":
                return Controller;
            case "Supervision":
                return Supervision;
            case "SFP":
                return SFP;
            case "SFPPLUS":
                return SFPPLUS;
            case "XFP":
                return XFP;
            case "IF":
                return IF;
            case "OpticalConnector":
                return OpticalConnector;
            case "FortyGETH":
                return FortyGETH;
            case "HundredGETH":
                return HundredGETH;
            case "GBIC":
                return GBIC;
            case "XENPAK":
                return XENPAK;
            case "X2":
                return X2;
            case "WDM":
                return WDM;
            case "Line":
                return Line;
            case "OTU1":
                return OTU1;
            case "OTU1e":
                return OTU1e;
            case "OTU2":
                return OTU2;
            case "OTU2e":
                return OTU2e;
            case "OTU3":
                return OTU3;
            case "OTU3e1":
                return OTU3e1;
            case "OTU3e2":
                return OTU3e2;
            case "OTU4":
                return OTU4;
            case "Lambda":
                return Lambda;
            case "Thru":
                return Thru;
            case "CLS":
                return CLS;
            case "OMD":
                return OMD;
            case "IOM":
                return IOM;
            case "EXP":
                return EXP;
            case "DCM":
                return DCM;
            case "Lambda_WDM_OSC":
                return Lambda_WDM_OSC;
            case "WDM_BAND":
                return WDM_BAND;
            case "ODU0":
                return ODU0;
            case "ODU1":
                return ODU1;
            case "ODU1e":
                return ODU1e;
            case "ODU1f":
                return ODU1f;
            case "ODU2":
                return ODU2;
            case "ODU2e":
                return ODU2e;
            case "ODU2f":
                return ODU2f;
            case "ODU3":
                return ODU3;
            case "ODU3e1":
                return ODU3e1;
            case "ODU3e2":
                return ODU3e2;
            case "ODU4":
                return ODU4;
            case "ODUFlex":
                return ODUFlex;
            case "ADSL":
                return ADSL;
            case "GPON":
                return GPON;
            case "ADSL2PLUS":
                return ADSL2PLUS;
            case "VDSL2":
                return VDSL2;
            case "POTS":
                return POTS;
            case "ISDN":
                return ISDN;
            case "RF":
                return RF;
            case "FC100":
                return FC100;
            case "FC200":
                return FC200;
            case "FC400":
                return FC400;
            case "FC800":
                return FC800;
            case "FC1200":
                return FC1200;
            case "TENGELAN":
                return TENGELAN;
            case "TENGEWAN":
                return TENGEWAN;
            case "FICON":
                return FICON;
            case "FICONEXPRESS":
                return FICONEXPRESS;
            case "FICON4G":
                return FICON4G;
            case "FICON8G":
                return FICON8G;
            case "ESCON":
                return ESCON;
            case "HD-SDI":
                return HD_SDI;
            case "DVB-ASI":
                return DVB_ASI;
            case "SDI":
                return SDI;
            case "FDDI":
                return FDDI;
            case "3G-SDI":
                return _3G_SDI;
            case "ALARM":
                return ALARM;
            case "Clock":
                return Clock;
            case "DCM_IN":
                return DCM_IN;
            case "DCM_OUT":
                return DCM_OUT;
            case "Line_IN":
                return Line_IN;
            case "Line_OUT":
                return Line_OUT;
            case "Main_Line":
                return Main_Line;
            case "MON_IN":
                return MON_IN;
            case "MON_OUT":
                return MON_OUT;
            case "phone":
                return phone;
            case "Protection_Line":
                return Protection_Line;
            case "Time Signal":
                return TimeSignal;
            case "VOA":
                return VOA;
            case "WDM_Even_Band":
                return WDM_Even_Band;
            case "WDM_IN":
                return WDM_IN;
            case "WDM_Odd_Band":
                return WDM_Odd_Band;
            case "WDM_OUT":
                return WDM_OUT;
            case "XGPON":
                return XGPON;
            case "NGPON":
                return NGPON;
            case "10GPON":
                return _10GPON;
            case "ONT":
                return ONT;
            case "OLT":
                return OLT;
            case "POS":
                return POS;
            case "CPOS":
                return CPOS;
            case "EXPI":
                return EXPI;
            case "EXPO":
                return EXPO;
            case "AM":
                return AM;
            case "DM":
                return DM;
            case "xDSL":
                return xDSL;
            case "HDSL":
                return HDSL;
            case "VDSL":
                return VDSL;
            case "RPR":
                return RPR;
            case "COMBO":
                return COMBO;
            case "GFAST":
                return GFAST;
            case "SHDSL":
                return SHDSL;
            case "Channel":
                return Channel;

            case "Channel_In":
                return Channel_In;

            case "Channel_Out":
                return Channel_Out;

            case "Comm":
                return Comm;

            case "Comm_In":
                return Comm_In;

            case "Comm_Out":
                return Comm_Out;

            case "Switch":
                return Switch;

            case "Switch_In":
                return Switch_In;

            case "Switch_Out":
                return Switch_Out;

            case "MPO":
                return MPO;

            case "NNI_OPT":
                return NNI_OPT;

            default:
                break;
        }
        return UNKNOWN;
    }

}

