
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "DGMOMGLHQYHJJTWH",
    nodeCode: "dgmomglhqyhjjtwhs"
})
export class Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHEntity extends Entity {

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
        originalDataField: 'MomDiagram',
        dataField: 'momDiagram',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDiagram',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDiagram: string;

    @NgField({
        originalDataField: 'MomPipelength',
        dataField: 'momPipelength',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPipelength',
    })
    momPipelength: any;

    @NgField({
        originalDataField: 'MomGasCutting',
        dataField: 'momGasCutting',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGasCutting',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGasCutting: string;

    @NgField({
        originalDataField: 'MomWeldPos1',
        dataField: 'momWeldPos1',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWeldPos1',
    })
    momWeldPos1: any;

    @NgField({
        originalDataField: 'MomPitch',
        dataField: 'momPitch',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPitch',
    })
    momPitch: any;

    @NgField({
        originalDataField: 'MomSlope',
        dataField: 'momSlope',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomSlope',
    })
    momSlope: any;

    @NgField({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomlsAbandon',
    })
    momlsAbandon: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomWeldPos2',
        dataField: 'momWeldPos2',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWeldPos2',
    })
    momWeldPos2: any;

    @NgField({
        originalDataField: 'MomFlatSteelOrientation',
        dataField: 'momFlatSteelOrientation',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'SX',
        path: 'MomFlatSteelOrientation',
    })
    momFlatSteelOrientation: any;

    @NgField({
        originalDataField: 'MomFlatSteelPost1',
        dataField: 'momFlatSteelPost1',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomFlatSteelPost1',
    })
    momFlatSteelPost1: any;

    @NgField({
        originalDataField: 'MomFlatSteelPost2',
        dataField: 'momFlatSteelPost2',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomFlatSteelPost2',
    })
    momFlatSteelPost2: any;

    @NgField({
        originalDataField: 'MomISendVal',
        dataField: 'momISendVal',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomISendVal',
    })
    momISendVal: any;

    @NgField({
        originalDataField: 'MomDrawType',
        dataField: 'momDrawType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDrawType',
    })
    momDrawType: any;

    @NgField({
        originalDataField: 'MomSelDraw',
        dataField: 'momSelDraw',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSelDraw',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSelDraw: string;

    @NgField({
        originalDataField: 'MomBgImage',
        dataField: 'momBgImage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBgImage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBgImage: string;

    @NgField({
        originalDataField: 'MomDrawNoView',
        dataField: 'momDrawNoView',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDrawNoView',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDrawNoView: string;

}