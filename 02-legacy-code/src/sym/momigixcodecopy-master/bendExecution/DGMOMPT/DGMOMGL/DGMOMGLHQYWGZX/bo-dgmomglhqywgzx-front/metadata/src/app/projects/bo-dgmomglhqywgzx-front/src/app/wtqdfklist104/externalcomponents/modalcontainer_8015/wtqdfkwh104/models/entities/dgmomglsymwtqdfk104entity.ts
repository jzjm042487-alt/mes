
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer8015wtqdfkwh104PictureBeforeEntity } from './picturebeforeentity';
import { Modalcontainer8015wtqdfkwh104PictureAfterEntity } from './pictureafterentity';
import { Modalcontainer8015wtqdfkwh104BillStateF962Entity } from './billstatef962entity';
import { Modalcontainer8015wtqdfkwh104ProcessInstanceF9dcEntity } from './processinstancef9dcentity';
import { Modalcontainer8015wtqdfkwh104AdministrativeInfo72d1Entity } from './administrativeinfo72d1entity';
import { Modalcontainer8015wtqdfkwh104GCJMSYMGCGL40a6Entity } from './gcjmsymgcgl40a6entity';
import { Modalcontainer8015wtqdfkwh104AttachmentInfo3ca1Entity } from './attachmentinfo3ca1entity';
import { Modalcontainer8015wtqdfkwh104AttachmentInfo2fe0Entity } from './attachmentinfo2fe0entity';

@NgEntity({
    originalCode: "DGMOMGLSYMWTQDFK104",
    nodeCode: "dgmomglsymwtqdfK104s"
})
export class Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Entity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomCodeNumber',
        dataField: 'momCodeNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCodeNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCodeNumber: string;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomPartNumber',
        dataField: 'momPartNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartNumber: string;

    @NgField({
        originalDataField: 'InspectionProcess',
        dataField: 'inspectionProcess',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InspectionProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    inspectionProcess: string;

    @NgField({
        originalDataField: 'ProblemDescription',
        dataField: 'problemDescription',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'ProblemDescription',
    })
    problemDescription: any;

    @NgField({
        originalDataField: 'MomChecker',
        dataField: 'momChecker',
        originalDataFieldType: 'String',
        defaultValue: '{"expr":"defaultfunction.getsessionvalue(\"username\")","sexpr":""}',
        initValue: '',
        path: 'MomChecker',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momChecker: string;

    @NgField({
        originalDataField: 'MomCheckTime',
        dataField: 'momCheckTime',
        originalDataFieldType: 'DateTime',
        defaultValue: '{"expr":"defaultfunction.getdatetimenow()","sexpr":""}',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCheckTime',
        enableTimeZone: true,
    })
    momCheckTime: string;

    @NgField({
        originalDataField: 'MomConfirmTime',
        dataField: 'momConfirmTime',
        originalDataFieldType: 'DateTime',
        defaultValue: '{"expr":"defaultfunction.getdatetimenow()","sexpr":""}',
        initValue: '0001-01-01T00:00:00',
        path: 'MomConfirmTime',
        enableTimeZone: true,
    })
    momConfirmTime: string;

    @NgField({
        originalDataField: 'MomConfirmUser',
        dataField: 'momConfirmUser',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomConfirmUser',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momConfirmUser: string;

    @NgField({
        originalDataField: 'RectificationMeasures',
        dataField: 'rectificationMeasures',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'RectificationMeasures',
    })
    rectificationMeasures: any;

    @NgField({
        originalDataField: 'HandlingSituation',
        dataField: 'handlingSituation',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'HandlingSituation',
    })
    handlingSituation: any;

    @NgField({
        originalDataField: 'ProcessingStatus',
        dataField: 'processingStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'ProcessingStatus',
    })
    processingStatus: any;

    @NgField({
        originalDataField: 'CJShortName',
        dataField: 'cjShortName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'CJShortName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    cjShortName: string;

    @NgList({
        dataField: 'pictureBefores',
        originalDataField: '',
        type: Modalcontainer8015wtqdfkwh104PictureBeforeEntity

    })

    pictureBefores: EntityList<Modalcontainer8015wtqdfkwh104PictureBeforeEntity>;
    @NgList({
        dataField: 'pictureAfters',
        originalDataField: '',
        type: Modalcontainer8015wtqdfkwh104PictureAfterEntity

    })

    pictureAfters: EntityList<Modalcontainer8015wtqdfkwh104PictureAfterEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: Modalcontainer8015wtqdfkwh104BillStateF962Entity
    })
    billStatus: Modalcontainer8015wtqdfkwh104BillStateF962Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: Modalcontainer8015wtqdfkwh104ProcessInstanceF9dcEntity
    })
    processInstance: Modalcontainer8015wtqdfkwh104ProcessInstanceF9dcEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer8015wtqdfkwh104AdministrativeInfo72d1Entity
    })
    momCreateEdit: Modalcontainer8015wtqdfkwh104AdministrativeInfo72d1Entity;
    @NgObject({
        dataField: 'momWorkshopId',
        originalDataField: 'MomWorkshopId',
        type: Modalcontainer8015wtqdfkwh104GCJMSYMGCGL40a6Entity
    })
    momWorkshopId: Modalcontainer8015wtqdfkwh104GCJMSYMGCGL40a6Entity;
    @NgObject({
        dataField: 'pictureBeforeRectification',
        originalDataField: 'PictureBeforeRectification',
        type: Modalcontainer8015wtqdfkwh104AttachmentInfo3ca1Entity
    })
    pictureBeforeRectification: Modalcontainer8015wtqdfkwh104AttachmentInfo3ca1Entity;
    @NgObject({
        dataField: 'pictureAfterRectification',
        originalDataField: 'PictureAfterRectification',
        type: Modalcontainer8015wtqdfkwh104AttachmentInfo2fe0Entity
    })
    pictureAfterRectification: Modalcontainer8015wtqdfkwh104AttachmentInfo2fe0Entity;
}