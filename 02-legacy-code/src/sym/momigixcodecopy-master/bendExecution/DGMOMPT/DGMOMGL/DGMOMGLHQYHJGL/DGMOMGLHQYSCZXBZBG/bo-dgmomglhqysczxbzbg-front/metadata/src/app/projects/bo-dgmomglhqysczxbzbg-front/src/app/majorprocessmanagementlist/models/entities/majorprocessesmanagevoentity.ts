
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MajorProcessesManageVo",
    nodeCode: "majorProcessesManageVos",
    allowEmpty: true
})
export class MajorProcessesManageVoEntity extends Entity {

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
        originalDataField: 'MomFactoryArea',
        dataField: 'momFactoryArea',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryArea: string;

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
        originalDataField: 'MomProcessNumber',
        dataField: 'momProcessNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNumber',
        dataField: 'momPartDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartDrawingNumber: string;

    @NgField({
        originalDataField: 'ComponentDrawingNumber',
        dataField: 'componentDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ComponentDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    componentDrawingNumber: string;

    @NgField({
        originalDataField: 'MomProcessesCount',
        dataField: 'momProcessesCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomProcessesCount',
    })
    momProcessesCount: any;

    @NgField({
        originalDataField: 'MomIssuedCount',
        dataField: 'momIssuedCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomIssuedCount',
    })
    momIssuedCount: any;

    @NgField({
        originalDataField: 'CurrentMajorProcess',
        dataField: 'currentMajorProcess',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'CurrentMajorProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    currentMajorProcess: string;

    @NgField({
        originalDataField: 'CurrentProcessDetails',
        dataField: 'currentProcessDetails',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'CurrentProcessDetails',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    currentProcessDetails: string;

    @NgField({
        originalDataField: 'PlanTime',
        dataField: 'planTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'PlanTime',
        enableTimeZone: true,
    })
    planTime: string;

    @NgField({
        originalDataField: 'TotalWorkingHours',
        dataField: 'totalWorkingHours',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TotalWorkingHours',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    totalWorkingHours: string;

    @NgField({
        originalDataField: 'SubmitWorkingHours',
        dataField: 'submitWorkingHours',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'SubmitWorkingHours',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    submitWorkingHours: string;

    @NgField({
        originalDataField: 'PlanStatus',
        dataField: 'planStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'a',
        path: 'PlanStatus',
    })
    planStatus: any;

}