
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartPlanld",
    nodeCode: "momPartPlanld"
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLCLFSCGL9ba3Entity extends Entity {

    @NgField({
        originalDataField: 'MomPartPlanld',
        dataField: 'momPartPlanld',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartPlanld.MomPartPlanld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartPlanld: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momPartPlanld_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartPlanld.MomPartPlanld_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartPlanld_ID: string;

    @NgField({
        originalDataField: 'momJobNumber',
        dataField: 'momPartPlanld_momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartPlanld.MomPartPlanld_momJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartPlanld_momJobNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingName',
        dataField: 'momPartPlanld_momPartsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartPlanld.MomPartPlanld_momPartsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartPlanld_momPartsDrawingName: string;

    @NgField({
        originalDataField: 'momPartsDrawingNumber',
        dataField: 'momPartPlanld_momPartsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartPlanld.MomPartPlanld_momPartsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartPlanld_momPartsDrawingNumber: string;

}