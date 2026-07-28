
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { PictureBeforeEntity } from './picturebeforeentity';
import { PictureAfterEntity } from './pictureafterentity';
import { BillStateE88EEntity } from './billstatee88eentity';
import { ProcessInstance7b80Entity } from './processinstance7b80entity';
import { AdministrativeInfoAe2AEntity } from './administrativeinfoae2aentity';
import { GCJMSYMGCGL40a6Entity } from './gcjmsymgcgl40a6entity';
import { AttachmentInfo53d1Entity } from './attachmentinfo53d1entity';
import { AttachmentInfo4725Entity } from './attachmentinfo4725entity';

@NgEntity({
    originalCode: "DGMOMGLSYMWTQDFK104",
    nodeCode: "dgmomglsymwtqdfK104s",
    allowEmpty: true
})
export class DGMOMGLSYMWTQDFK104Entity extends Entity {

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
        initValue: '0001-01-01T00:00:00',
        path: 'MomCheckTime',
        enableTimeZone: true,
    })
    momCheckTime: string;

    @NgField({
        originalDataField: 'MomConfirmTime',
        dataField: 'momConfirmTime',
        originalDataFieldType: 'DateTime',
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
        type: PictureBeforeEntity

    })

    pictureBefores: EntityList<PictureBeforeEntity>;
    @NgList({
        dataField: 'pictureAfters',
        originalDataField: '',
        type: PictureAfterEntity

    })

    pictureAfters: EntityList<PictureAfterEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillStateE88EEntity
    })
    billStatus: BillStateE88EEntity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance7b80Entity
    })
    processInstance: ProcessInstance7b80Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoAe2AEntity
    })
    momCreateEdit: AdministrativeInfoAe2AEntity;
    @NgObject({
        dataField: 'momWorkshopId',
        originalDataField: 'MomWorkshopId',
        type: GCJMSYMGCGL40a6Entity
    })
    momWorkshopId: GCJMSYMGCGL40a6Entity;
    @NgObject({
        dataField: 'pictureBeforeRectification',
        originalDataField: 'PictureBeforeRectification',
        type: AttachmentInfo53d1Entity
    })
    pictureBeforeRectification: AttachmentInfo53d1Entity;
    @NgObject({
        dataField: 'pictureAfterRectification',
        originalDataField: 'PictureAfterRectification',
        type: AttachmentInfo4725Entity
    })
    pictureAfterRectification: AttachmentInfo4725Entity;
}